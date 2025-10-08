package v0;

/* loaded from: classes12.dex */
public final class p2 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f377570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e2 f377571b;

    public p2(k2 k2Var, e2 e2Var) {
        this.f377570a = k2Var;
        this.f377571b = e2Var;
    }

    @Override // j1.z1
    public void dispose() {
        k2 k2Var = this.f377570a;
        k2Var.getClass();
        e2 animation = this.f377571b;
        kotlin.jvm.internal.o.g(animation, "animation");
        k2Var.f377499h.remove(animation);
    }
}
