package xs0;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f427422d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(b2 b2Var) {
        super(0);
        this.f427422d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f427422d;
        os0.d dVarX3 = b2Var.X3();
        os0.v vVar = (os0.v) dVarX3;
        kotlinx.coroutines.l.d(vVar.f322060g.getMainScope(), null, null, new os0.p(false, vVar, new n(b2Var), vVar.f322060g, null), 3, null);
        return oh5.f0.f319900a;
    }
}
