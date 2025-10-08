package ri0;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wm4.s0 f346196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j0 j0Var, wm4.s0 s0Var) {
        super(0);
        this.f346195d = j0Var;
        this.f346196e = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar;
        lc0.y yVar;
        j1 j1Var = this.f346195d.f346182p;
        if (j1Var != null) {
            wm4.s0 effect = this.f346196e;
            kotlin.jvm.internal.o.g(effect, "effect");
            x1 x1Var = j1Var.I;
            if (x1Var != null && (cVar = x1Var.f346271c) != null && (yVar = cVar.f346130f) != null) {
                ((wm4.d1) effect).a(yVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
