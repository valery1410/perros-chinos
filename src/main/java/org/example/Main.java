package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("perros coreanos🌭");
        System.out.println("1.perro lobo: salchicha ranchera doble y papas picantes---> $20000");
        System.out.println("2.perro hermafrodita: triple tocineta y salchicha XL--->$30000");
        System.out.println("3.perro marinero:salchicha de langosta--->40000");
        System.out.println("4.perro  montañero:platanitos y mayonesa de aguardiente--->25000");
        System.out.println("5.perro caleño:salchicha con  salsa de chontaduro--->$20000");
        System.out.println("6.perro barranquillero:butifarra y suero costeño--->18000");
        System.out.println("7.perro venezolano:salchicha empanizada en harina pan y diablito--->16000");
        System.out.println("8.perro infiel:carne mixta con salsa picante--->$10000");
        System.out.println("9.perro vegetariano:salchicha de carve con salsa soya--->$30000");
        System.out.println("10.perro africano:longaniza--->$11000");
        System.out.println("11.terminar orden");
        Scanner leerOrden=new Scanner(System.in);
        Integer opcion =0;
        while (opcion != 11){
            System.out.println("bienvenidos a perritos coreanos👨‍🍳");
            System.out.println("registro de pedidos:");
            System.out.println("que perro deseas ordenar:");
            Integer cantidadPerros=leerOrden.nextInt();

            //evaluando el pedido
            System.out.println("su perro elegido fue......");
            System.out.println("la cantidad de perros fue.....");
            
        }

        }
    }
