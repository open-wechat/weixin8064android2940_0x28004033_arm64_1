package nz4;

/* loaded from: classes13.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f315789d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(j1 j1Var) {
        super(0);
        this.f315789d = j1Var;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f315789d;
        ft4.f fVarD3 = j1Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.z());
        }
        ft4.f fVarD32 = j1Var.D3();
        if (fVarD32 != null) {
            jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196543m);
            nVar.f284759c = false;
            nVar.f284763k = com.tencent.mm.ui.report.h.f196504g;
            fVarD32.v(nVar);
        }
        return oh5.f0.f319900a;
    }
}
