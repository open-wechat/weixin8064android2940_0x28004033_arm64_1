package w0;

/* loaded from: classes12.dex */
public final class e1 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387872a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0.o f387873b;

    public e1(j1.u2 u2Var, y0.o oVar) {
        this.f387872a = u2Var;
        this.f387873b = oVar;
    }

    @Override // j1.z1
    public void dispose() {
        j1.u2 u2Var = this.f387872a;
        y0.i iVar = (y0.i) u2Var.getValue();
        if (iVar != null) {
            ((y0.p) this.f387873b).b(new y0.j(iVar));
            u2Var.setValue(null);
        }
    }
}
