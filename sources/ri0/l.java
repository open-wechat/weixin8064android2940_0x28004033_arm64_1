package ri0;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f346198d;

    /* renamed from: e */
    public final /* synthetic */ wm4.v0 f346199e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j0 j0Var, wm4.v0 v0Var) {
        super(0);
        this.f346198d = j0Var;
        this.f346199e = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        lc0.y yVar;
        j1 j1Var = this.f346198d.f346182p;
        if (j1Var != null) {
            wm4.v0 effect = this.f346199e;
            kotlin.jvm.internal.o.g(effect, "effect");
            x1 x1Var = j1Var.I;
            if (x1Var != null) {
                x1Var.f346278j = effect;
                c cVar = x1Var.f346271c;
                if (cVar != null && (yVar = cVar.f346130f) != null) {
                    ((wm4.g1) effect).a(yVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
