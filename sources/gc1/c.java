package gc1;

/* loaded from: classes6.dex */
public abstract class c {
    public static String a(String[] strArr) {
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        return "," + (str.replaceFirst(",", "") + " )");
    }
}
