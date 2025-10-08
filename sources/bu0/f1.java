package bu0;

/* loaded from: classes4.dex */
public abstract class f1 {
    public static String a(String str, int i16, String str2) {
        StringBuilder sb6 = new StringBuilder("mmkv_biztransfer");
        sb6.append(str);
        sb6.append("_");
        sb6.append(i16);
        if (str2 != null) {
            sb6.append("_");
            sb6.append(str2);
        }
        return sb6.toString();
    }
}
