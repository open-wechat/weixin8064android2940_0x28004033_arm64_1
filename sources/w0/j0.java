package w0;

/* loaded from: classes12.dex */
public final class j0 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387936a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0.o f387937b;

    public j0(j1.u2 u2Var, y0.o oVar) {
        this.f387936a = u2Var;
        this.f387937b = oVar;
    }

    @Override // j1.z1
    public void dispose() {
        j1.u2 u2Var = this.f387936a;
        y0.d dVar = (y0.d) u2Var.getValue();
        if (dVar != null) {
            y0.e eVar = new y0.e(dVar);
            y0.o oVar = this.f387937b;
            if (oVar != null) {
                ((y0.p) oVar).b(eVar);
            }
            u2Var.setValue(null);
        }
    }
}
