package ri0;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f346201d;

    /* renamed from: e */
    public final /* synthetic */ wm4.y0 f346202e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(j0 j0Var, wm4.y0 y0Var) {
        super(0);
        this.f346201d = j0Var;
        this.f346202e = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f346201d.f346182p;
        if (j1Var != null) {
            wm4.y0 effect = this.f346202e;
            kotlin.jvm.internal.o.g(effect, "effect");
            if (j1Var.f346193y == null) {
                j1Var.f346193y = new a2();
            }
            a2 a2Var = j1Var.f346193y;
            if (a2Var != null) {
                a2Var.a(effect);
            }
        }
        return oh5.f0.f319900a;
    }
}
