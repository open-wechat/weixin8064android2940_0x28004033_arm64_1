package x0;

/* loaded from: classes12.dex */
public final class d1 implements j1.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f418698a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0.o f418699b;

    public d1(j1.u2 u2Var, y0.o oVar) {
        this.f418698a = u2Var;
        this.f418699b = oVar;
    }

    @Override // j1.z1
    public void dispose() {
        j1.u2 u2Var = this.f418698a;
        y0.b bVar = (y0.b) u2Var.getValue();
        if (bVar != null) {
            y0.o oVar = this.f418699b;
            if (oVar != null) {
                ((y0.p) oVar).b(new y0.a(bVar));
            }
            u2Var.setValue(null);
        }
    }
}
