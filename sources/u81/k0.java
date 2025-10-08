package u81;

/* loaded from: classes8.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371367e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(c1 c1Var, int i16) {
        super(0);
        this.f371366d = c1Var;
        this.f371367e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String strA = t81.u.f362323l.a(this.f371367e);
        c1 c1Var = this.f371366d;
        c1Var.getClass();
        t21.h hVarB = c1Var.f371320e.b();
        w0 w0Var = new w0(c1Var, strA);
        t21.l lVar = hVarB.f360319c;
        if (lVar != null) {
            hVarB.f360318b.g(new s21.j(hVarB.a(lVar), hVarB.f360319c.f360334a, strA), w0Var);
        }
        return oh5.f0.f319900a;
    }
}
