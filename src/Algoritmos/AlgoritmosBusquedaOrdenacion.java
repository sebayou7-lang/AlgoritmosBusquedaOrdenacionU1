package Algoritmos;

import java.util.Arrays;

public final class AlgoritmosBusquedaOrdenacion {

    private AlgoritmosBusquedaOrdenacion() {}

    // -------------------------
    // Validaciones y utilidades
    // -------------------------
    private static void requireArray(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("El arreglo no puede ser null.");
    }

    private static boolean isSortedNonDecreasing(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) return false;
        }
        return true;
    }

    // -------------------------
    // Búsquedas (devuelven #comparaciones)
    // -------------------------

    // Búsqueda Secuencial
    public static int busquedaSecuencial(int[] arr, int valor) {
        requireArray(arr);
        int comparaciones = 0;

        for (int x : arr) {
            comparaciones++;
            if (x == valor) return comparaciones;
        }
        return comparaciones;
    }

    // Búsqueda Binaria 
    public static int busquedaBinaria(int[] arr, int valor) {
        requireArray(arr);
        if (arr.length == 0) return 0;
        if (!isSortedNonDecreasing(arr)) {
            throw new IllegalArgumentException("Búsqueda binaria requiere un arreglo ordenado (ascendente).");
        }

        int comparaciones = 0;
        int inicio = 0, fin = arr.length - 1;

        while (inicio <= fin) {
            comparaciones++;
            int medio = inicio + ((fin - inicio) >>> 1);

            int actual = arr[medio];
            if (actual == valor) return comparaciones;
            if (actual < valor) inicio = medio + 1;
            else fin = medio - 1;
        }
        return comparaciones;
    }

    // Búsqueda por Interpolación 
    public static int busquedaInterpolacion(int[] arr, int valor) {
        requireArray(arr);
        if (arr.length == 0) return 0;
        if (!isSortedNonDecreasing(arr)) {
            throw new IllegalArgumentException("Búsqueda por interpolación requiere un arreglo ordenado (ascendente).");
        }

        int comparaciones = 0;
        int inicio = 0, fin = arr.length - 1;

        while (inicio <= fin && valor >= arr[inicio] && valor <= arr[fin]) {
            comparaciones++;

            int a = arr[inicio];
            int b = arr[fin];
            int rango = b - a;

            // Evita división por cero cuando el segmento tiene valores iguales (ej: [5,5,5,5])
            if (rango == 0) {
                return (a == valor) ? comparaciones : comparaciones;
            }

            long numerador = (long) (valor - a) * (fin - inicio);
            int pos = (int) (inicio + (numerador / rango));

            // Blindaje por si el cálculo cae fuera (por overflow o datos raros)
            if (pos < inicio) pos = inicio;
            if (pos > fin) pos = fin;

            int actual = arr[pos];
            if (actual == valor) return comparaciones;
            if (actual < valor) inicio = pos + 1;
            else fin = pos - 1;
        }

        return comparaciones;
    }

    // -------------------------
    // Ordenamientos (devuelven #comparaciones)
    // -------------------------

    // Bubble Sort 
    public static int bubbleSort(int[] arr) {
        requireArray(arr);
        int comparaciones = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean huboSwap = false;

            for (int j = 0; j < n - i - 1; j++) {
                comparaciones++;
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                    huboSwap = true;
                }
            }

            if (!huboSwap) break;
        }
        return comparaciones;
    }

    // Selection Sort 
    public static int selectionSort(int[] arr) {
        requireArray(arr);
        int comparaciones = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;

            for (int j = i + 1; j < n; j++) {
                comparaciones++;
                if (arr[j] < arr[minIdx]) minIdx = j;
            }

            if (minIdx != i) {
                int tmp = arr[minIdx];
                arr[minIdx] = arr[i];
                arr[i] = tmp;
            }
        }
        return comparaciones;
    }

    // Merge Sort (wrapper limpio)
    public static int mergeSort(int[] arr) {
        requireArray(arr);
        if (arr.length < 2) return 0;
        int[] aux = new int[arr.length];
        return mergeSort(arr, aux, 0, arr.length - 1);
    }

    private static int mergeSort(int[] arr, int[] aux, int l, int r) {
        int comparaciones = 0;
        if (l >= r) return 0;

        int m = l + ((r - l) >>> 1);
        comparaciones += mergeSort(arr, aux, l, m);
        comparaciones += mergeSort(arr, aux, m + 1, r);
        comparaciones += merge(arr, aux, l, m, r);

        return comparaciones;
    }

    private static int merge(int[] arr, int[] aux, int l, int m, int r) {
        int comparaciones = 0;

        // Copiamos solo el tramo que se va a mezclar
        for (int i = l; i <= r; i++) aux[i] = arr[i];

        int i = l;
        int j = m + 1;
        int k = l;

        while (i <= m && j <= r) {
            comparaciones++;
            if (aux[i] <= aux[j]) arr[k++] = aux[i++];
            else arr[k++] = aux[j++];
        }

        while (i <= m) arr[k++] = aux[i++];
        while (j <= r) arr[k++] = aux[j++];

        return comparaciones;
    }

    // Shell Sort 
    public static int shellSort(int[] arr) {
        requireArray(arr);
        int comparaciones = 0;
        int n = arr.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                while (j >= gap) {
                    comparaciones++;
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        j -= gap;
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
            }
        }
        return comparaciones;
    }

    // -------------------------
    // Demo
    // -------------------------
    public static void main(String[] args) {
        int[] arrayOrdenado = {3, 8, 12, 34, 84, 91, 110};
        int[] valoresBusqueda = {45, 54};

        for (int valor : valoresBusqueda) {
            System.out.println("\nBúsqueda del número " + valor + ":");
            System.out.println("Secuencial: " + busquedaSecuencial(arrayOrdenado, valor) + " comparaciones");
            System.out.println("Binaria: " + busquedaBinaria(arrayOrdenado, valor) + " comparaciones");
            System.out.println("Interpolación: " + busquedaInterpolacion(arrayOrdenado, valor) + " comparaciones");
        }

        int[] arrayOriginal = {3, 8, 12, 34, 84, 91, 110};

        System.out.println("\nOrdenación con diferentes algoritmos:");
        int[] copia;

        copia = arrayOriginal.clone();
        System.out.println("Bubble Sort: " + bubbleSort(copia) + " comparaciones | " + Arrays.toString(copia));

        copia = arrayOriginal.clone();
        System.out.println("Selection Sort: " + selectionSort(copia) + " comparaciones | " + Arrays.toString(copia));

        copia = arrayOriginal.clone();
        System.out.println("Merge Sort: " + mergeSort(copia) + " comparaciones | " + Arrays.toString(copia));

        copia = arrayOriginal.clone();
        System.out.println("Shell Sort: " + shellSort(copia) + " comparaciones | " + Arrays.toString(copia));
    }
}
