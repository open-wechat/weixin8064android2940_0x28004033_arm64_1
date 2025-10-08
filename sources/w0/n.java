package w0;

/* loaded from: classes12.dex */
public final class n implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387987a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0.o f387988b;

    public n(j1.u2 u2Var, y0.o oVar) {
        this.f387987a = u2Var;
        this.f387988b = oVar;
    }

    @Override // j1.z1
    public void dispose() {
        j1.u2 u2Var = this.f387987a;
        y0.r rVar = (y0.r) u2Var.getValue();
        if (rVar != null) {
            ((y0.p) this.f387988b).b(new y0.q(rVar));
            u2Var.setValue(null);
        }
    }
}
