package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<String, Integer> votes = new LinkedHashMap<>();

        System.out.print("Enter the file full path: ");
        String path = sc.nextLine();

        try(BufferedReader br = new BufferedReader(new FileReader(path))){

            String line = br.readLine();

            while (line != null){
                String[] fields = line.split(",");
                String name = fields[0];
                int count = Integer.parseInt(fields[1]);

//          Nesse bloco eu leio o arquivo linha por linha, separando o nome e a quantidade de votos.
//          Primeiro uso containsKey(name) para verificar se o nome já existe no Map.
//          Se existir, significa que já tem votos guardados para essa pessoa, então uso compute para atualizar:
//          ele pega o valor atual daquela chave e soma com o novo valor encontrado.
//          Se não existir, uso put(name, count) para adicionar esse nome pela primeira vez no Map com a quantidade de votos recebida.
//          No final, uso keySet() para acessar todas as chaves (nomes) do Map, e get(key) para pegar o total de votos acumulados
//          e imprimir tudo na ordem que foi lido, já que o Map é um LinkedHashMap.
                if (votes.containsKey(name)){
                    votes.compute(name, (k, totalVotes) -> count + totalVotes);
                } else {
                    votes.put(name, count);
                }

                line = br.readLine();;
            }

            for (String key : votes.keySet()){
                System.out.println(key + ", " + votes.get(key));
            }
        } catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
