package Aula2;

import java.util.Scanner;

public class Exemplo1 {
	public static void main(String[] args) {
		//ENTRADA
		double nota1, nota2, nota3, nota4, media;
		Scanner ler = new Scanner(System.in);
		System.out.println("informe a nota 1: ");
		nota1 = ler.nextDouble();
		
		System.out.println("informe a nota 2: ");
		nota2 = ler.nextDouble();
		
		System.out.println("informe a nota 3: ");
		nota3 = ler.nextDouble();
		
		System.out.println("informe a nota 4: ");
		nota4 = ler.nextDouble();
		ler.close();
		
		//PROCESSAMENTO
		media =  ((nota1+nota2+nota3+nota4)/4);
		
		//SAIDA
		if (media>=7){
		System.out.println("A media é: " + media + " Aprovado!");
		}else{
		System.out.println("A media é: " + media + " Reprovado!");
			
		}
		
		
	}

}
