package EJERCICIOS;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que implementa dos funciones recursivas:
 * 1. Buscar un elemento en una lista
 * 2. Sumar todos los elementos de una lista

 * Ambos métodos utilizan enfoque puramente recursivo como lo solicitan la actividad
 */
public class BusquedaYSumaRecursiva {

    public static void main(String[] args) {
        System.out.println("=== BÚSQUEDA Y SUMA RECURSIVA EN LISTAS ===\n");

        // Crear lista de ejemplo
        List<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(25);
        numeros.add(30);
        numeros.add(15);
        numeros.add(40);
        numeros.add(5);

        System.out.println("Lista de números: " + numeros);
        System.out.println("Tamaño de la lista: " + numeros.size());

        // Ejercicio 1: Buscar elemento en lista
        System.out.println("\n=== EJERCICIO 1: BUSCAR ELEMENTO EN LISTA ===");

        int elementoABuscar1 = 30;
        boolean encontrado1 = buscarElementoRecursivo(numeros, elementoABuscar1, 0);
        System.out.println("¿Está " + elementoABuscar1 + " en la lista?: " + encontrado1);

        int elementoABuscar2 = 100;
        boolean encontrado2 = buscarElementoRecursivo(numeros, elementoABuscar2, 0);
        System.out.println("¿Está " + elementoABuscar2 + " en la lista?: " + encontrado2);

        int elementoABuscar3 = 5;
        boolean encontrado3 = buscarElementoRecursivo(numeros, elementoABuscar3, 0);
        System.out.println("¿Está " + elementoABuscar3 + " en la lista?: " + encontrado3);


        // Ejercicio 2: Sumar elementos de lista
        System.out.println("\n=== EJERCICIO 2: SUMA DE ELEMENTOS DE LISTA ===");

        int sumaTotal = sumarElementosRecursivo(numeros, 0);
        System.out.println("Suma total de todos los elementos: " + sumaTotal);

        // Verificación manual
        int sumaManual = 10 + 25 + 30 + 15 + 40 + 5;
        System.out.println("Verificación manual: " + sumaManual);
        System.out.println("¿Coinciden los resultados?: " + (sumaTotal == sumaManual));

        // Pruebas con listas especiales
        System.out.println("\n=== PRUEBAS CON LISTAS ESPECIALES ===");

        // Lista vacía
        List<Integer> listaVacia = new ArrayList<>();
        System.out.println("Lista vacía: " + listaVacia);
        System.out.println("¿Está 5 en lista vacía?: " + buscarElementoRecursivo(listaVacia, 5, 0));
        System.out.println("Suma de lista vacía: " + sumarElementosRecursivo(listaVacia, 0));

        // Lista con un solo elemento
        List<Integer> listaUnElemento = new ArrayList<>();
        listaUnElemento.add(42);
        System.out.println("\nLista con un elemento: " + listaUnElemento);
        System.out.println("¿Está 42 en la lista?: " + buscarElementoRecursivo(listaUnElemento, 42, 0));
        System.out.println("¿Está 10 en la lista?: " + buscarElementoRecursivo(listaUnElemento, 10, 0));
        System.out.println("Suma de lista con un elemento: " + sumarElementosRecursivo(listaUnElemento, 0));

        // Lista con elementos negativos
        List<Integer> listaNegativos = new ArrayList<>();
        listaNegativos.add(-5);
        listaNegativos.add(10);
        listaNegativos.add(-15);
        listaNegativos.add(20);
        System.out.println("\nLista con negativos: " + listaNegativos);
        System.out.println("¿Está -15 en la lista?: " + buscarElementoRecursivo(listaNegativos, -15, 0));
        System.out.println("¿Está 0 en la lista?: " + buscarElementoRecursivo(listaNegativos, 0, 0));
        System.out.println("Suma de lista con negativos: " + sumarElementosRecursivo(listaNegativos, 0));
    }

    /**
     * EJERCICIO 1: Buscar un elemento en una lista de forma recursiva
     *
     * @param lista    La lista donde buscar
     * @param elemento El elemento a buscar
     * @param indice   El índice actual en la búsqueda
     * @return true si el elemento está en la lista, false en caso contrario
     */

    public static boolean buscarElementoRecursivo(List<Integer> lista, int elemento, int indice) {
        // CASO BASE 1: Si hemos llegado al final de la lista, el elemento no está
        if (indice >= lista.size()) {
            return false;
        }
        // CASO BASE 2: Si encontramos el elemento en la posición actual
        if (lista.get(indice) == elemento) {
            return true;
        }
        // CASO RECURSIVO: Buscar en el resto de la lista (desde el siguiente índice)
        return buscarElementoRecursivo(lista, elemento, indice + 1);
    }

    /**
     * EJERCICIO 2: Sumar todos los elementos de una lista de forma recursiva
     *
     * @param lista  La lista cuyos elementos queremos sumar
     * @param indice El índice actual en la suma
     * @return La suma de todos los elementos de la lista
     */
    public static int sumarElementosRecursivo(List<Integer> lista, int indice) {
        // CASO BASE: Sí hemos llegado al final de la lista, retornar 0
        if (indice >= lista.size()) {
            return 0;
        }
        // CASO RECURSIVO: Sumar el elemento actual + la suma del resto de la lista
        return lista.get(indice) + sumarElementosRecursivo(lista, indice + 1);
    }


}
    


