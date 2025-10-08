package ri0;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wm4.p0 f346166e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j0 j0Var, wm4.p0 p0Var) {
        super(0);
        this.f346165d = j0Var;
        this.f346166e = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        lc0.y yVar;
        j1 j1Var = this.f346165d.f346182p;
        if (j1Var != null) {
            wm4.p0 effect = this.f346166e;
            kotlin.jvm.internal.o.g(effect, "effect");
            x1 x1Var = j1Var.I;
            if (x1Var != null) {
                x1Var.f346281m = effect;
                c cVar = x1Var.f346271c;
                if (cVar != null && (yVar = cVar.f346130f) != null) {
                    ((wm4.j0) effect).a(yVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
