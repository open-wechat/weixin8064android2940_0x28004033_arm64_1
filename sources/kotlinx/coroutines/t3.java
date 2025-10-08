package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class t3 {

    /* renamed from: a, reason: collision with root package name */
    public static final t3 f293325a = new t3();

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f293326b = new ThreadLocal();

    public final v1 a() {
        ThreadLocal threadLocal = f293326b;
        v1 v1Var = (v1) threadLocal.get();
        if (v1Var != null) {
            return v1Var;
        }
        k kVar = new k(Thread.currentThread());
        threadLocal.set(kVar);
        return kVar;
    }
}
