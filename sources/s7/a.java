package s7;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static b f352738a;

    public static boolean a(String str) {
        b bVar;
        synchronized (a.class) {
            bVar = f352738a;
            if (bVar == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return bVar.a(str, 0);
    }
}
