package af0;

/* loaded from: classes6.dex */
public abstract class d {
    public static final String a(String str, String str2) {
        if (!str.contains(":") && str.length() >= 1) {
            return str;
        }
        String[] strArrSplit = str.split(":");
        String str3 = strArrSplit[0];
        return (str3 == null || str3.length() <= 0) ? str2 : strArrSplit[0];
    }
}
