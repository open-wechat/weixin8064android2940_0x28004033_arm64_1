package ci;

/* loaded from: classes11.dex */
public abstract class b {
    public static Object a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str + " must not be null");
    }
}
