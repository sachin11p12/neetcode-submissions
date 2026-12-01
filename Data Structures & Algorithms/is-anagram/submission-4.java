class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char arrayA[] =s.toCharArray();
        char arrayB[] =t.toCharArray();

        Arrays.sort(arrayA);
        Arrays.sort(arrayB);

        int indexA = 0, indexB =0;
        int len = arrayA.length;

        while(indexA < len && indexB < len){
            if(arrayA[indexA] != arrayB[indexB]){
                return false;
            }
            indexA++;
            indexB++;
        }
        return true;
    }
}
