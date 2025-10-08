package ri0;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f346155d;

    /* renamed from: e */
    public final /* synthetic */ wm4.t0 f346156e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j0 j0Var, wm4.t0 t0Var) {
        super(0);
        this.f346155d = j0Var;
        this.f346156e = t0Var;
    }

    @Override // di5.a
    public Object invoke() {
        lc0.y yVar;
        j1 j1Var = this.f346155d.f346182p;
        if (j1Var != null) {
            wm4.t0 effect = this.f346156e;
            kotlin.jvm.internal.o.g(effect, "effect");
            x1 x1Var = j1Var.I;
            if (x1Var != null) {
                x1Var.f346279k = effect;
                c cVar = x1Var.f346271c;
                if (cVar != null && (yVar = cVar.f346130f) != null) {
                    ((wm4.e1) effect).a(yVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
