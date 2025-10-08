package sv0;

/* loaded from: classes4.dex */
public abstract class c {
    public static String a(String str, long j16) {
        if (j16 == 0) {
            return String.format(str + "&enc%d", 314159265L);
        }
        return String.format(str + "&enc%d", Long.valueOf(j16));
    }
}
