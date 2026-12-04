/* dato un arr di numeri casuale da 1 a 100 creare un secondo array con i multipli dati da numero in input */

import java.util.Random;
import java.util.Scanner;

public class MultipliK {
    public void carica (int[] array){
        Random random= new Random();
        for (int i = 0; i < array.length; i++) {
            array[i]=random.nextInt(100)+1;
        }
    }
    public void stampa(int[] array){
        for (int i = 0; i < array.length; i++) {
            if(array[i]!=0){
                System.out.print(array[i]+" ");
            }

            }

        }
    static int[] multipli(int array[],int num){
        int[] array2=new int[array.length];
        int cont=0;
        for (int i = 0; i < array.length; i++) {
                if(array[i]%num==0){
                    array2[cont]=array[i];
                    cont++;
            }
        }
        return  array2;
    }
    public void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.print("inserire la dimensione: ");
        int dim=in.nextInt();
        int[] array=new int[dim],array1=new int[dim];
        carica(array);
        stampa(array);
        System.out.print("\n inserire k: ");
        int k=in.nextInt();
        array1=multipli(array,k);
        stampa(array1);

    }
}