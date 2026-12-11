class Solution {
    public int[] twoSum(int[] a, int t) {
        HashMap <Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<a.length;i++){
            if(hm.containsKey(t-a[i])){
                int [] ans={hm.get(t-a[i]),i};
                return ans;
            }
            hm.put(a[i],i);
        }
        return null;
    }
}