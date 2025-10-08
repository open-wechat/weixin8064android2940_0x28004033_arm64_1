package f1;

/* loaded from: classes12.dex */
public final class h4 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f225057a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0.o f225058b;

    public h4(j1.u2 u2Var, y0.o oVar) {
        this.f225057a = u2Var;
        this.f225058b = oVar;
    }

    @Override // j1.z1
    public void dispose() {
        j1.u2 u2Var = this.f225057a;
        y0.r rVar = (y0.r) u2Var.getValue();
        if (rVar != null) {
            y0.q qVar = new y0.q(rVar);
            y0.o oVar = this.f225058b;
            if (oVar != null) {
                ((y0.p) oVar).b(qVar);
            }
            u2Var.setValue(null);
        }
    }
}
