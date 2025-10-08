package kotlinx.coroutines;

/* loaded from: classes12.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h1 f292821a;

    static {
        String property;
        h1 h1Var;
        int i16 = kotlinx.coroutines.internal.n0.f293160a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            o0 o0Var = p1.f293214a;
            Object obj = kotlinx.coroutines.internal.b0.f293133a;
            yk5.a aVar = ((yk5.a) obj).f437514h;
            h1Var = !(obj instanceof h1) ? c1.f292807n : (h1) obj;
        } else {
            h1Var = c1.f292807n;
        }
        f292821a = h1Var;
    }
}
