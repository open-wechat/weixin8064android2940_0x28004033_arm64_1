package v0;

/* loaded from: classes12.dex */
public final class l2 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f377513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k2 f377514b;

    public l2(k2 k2Var, k2 k2Var2) {
        this.f377513a = k2Var;
        this.f377514b = k2Var2;
    }

    @Override // j1.z1
    public void dispose() {
        k2 k2Var = this.f377513a;
        k2Var.getClass();
        k2 transition = this.f377514b;
        kotlin.jvm.internal.o.g(transition, "transition");
        k2Var.f377500i.remove(transition);
    }
}
