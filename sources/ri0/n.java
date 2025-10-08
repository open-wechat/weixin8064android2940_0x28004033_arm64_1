package ri0;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f346204d;

    /* renamed from: e */
    public final /* synthetic */ wm4.u0 f346205e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(j0 j0Var, wm4.u0 u0Var) {
        super(0);
        this.f346204d = j0Var;
        this.f346205e = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        lc0.y yVar;
        j1 j1Var = this.f346204d.f346182p;
        if (j1Var != null) {
            wm4.u0 effect = this.f346205e;
            kotlin.jvm.internal.o.g(effect, "effect");
            x1 x1Var = j1Var.I;
            if (x1Var != null) {
                x1Var.f346280l = effect;
                c cVar = x1Var.f346271c;
                if (cVar != null && (yVar = cVar.f346130f) != null) {
                    ((wm4.f1) effect).a(yVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
