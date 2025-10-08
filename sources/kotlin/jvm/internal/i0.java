package kotlin.jvm.internal;

import ni5.g4;

/* loaded from: classes14.dex */
public abstract class i0 {

    /* renamed from: a */
    public static final j0 f292783a;

    /* renamed from: b */
    public static final ki5.d[] f292784b;

    static {
        j0 j0Var = null;
        try {
            j0Var = (j0) g4.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (j0Var == null) {
            j0Var = new j0();
        }
        f292783a = j0Var;
        f292784b = new ki5.d[0];
    }

    public static ki5.d a(Class cls) {
        return f292783a.b(cls);
    }

    public static ki5.f b(Class cls, String str) {
        return f292783a.c(cls, str);
    }

    public static ki5.j c(r rVar) {
        return f292783a.d(rVar);
    }

    public static ki5.l d(t tVar) {
        return f292783a.e(tVar);
    }

    public static ki5.u e(z zVar) {
        return f292783a.g(zVar);
    }
}
