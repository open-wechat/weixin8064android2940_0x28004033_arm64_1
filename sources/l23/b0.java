package l23;

/* loaded from: classes8.dex */
public abstract class b0 extends c0 {

    /* renamed from: d, reason: collision with root package name */
    public di5.l f295320d;

    @Override // l23.c0
    public final boolean g() {
        return false;
    }

    public b0 q() throws IllegalAccessException, InstantiationException {
        Object objNewInstance = getClass().newInstance();
        kotlin.jvm.internal.o.f(objNewInstance, "newInstance(...)");
        return (b0) objNewInstance;
    }

    public final di5.l r() {
        di5.l lVar = this.f295320d;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.o.o("callback");
        throw null;
    }

    public abstract void s(a0 a0Var);
}
