package v0;

/* loaded from: classes12.dex */
public final class n2 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f377546a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b2 f377547b;

    public n2(k2 k2Var, b2 b2Var) {
        this.f377546a = k2Var;
        this.f377547b = b2Var;
    }

    @Override // j1.z1
    public void dispose() {
        e2 e2Var;
        k2 k2Var = this.f377546a;
        k2Var.getClass();
        b2 deferredAnimation = this.f377547b;
        kotlin.jvm.internal.o.g(deferredAnimation, "deferredAnimation");
        a2 a2Var = deferredAnimation.f377388c;
        if (a2Var == null || (e2Var = a2Var.f377359d) == null) {
            return;
        }
        k2Var.f377499h.remove(e2Var);
    }
}
