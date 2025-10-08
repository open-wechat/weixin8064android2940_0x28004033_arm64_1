package b1;

/* loaded from: classes12.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f10601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f10602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(r1 r1Var, q qVar) {
        super(0);
        this.f10601d = r1Var;
        this.f10602e = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        float fD;
        float fE;
        r1 r1Var = this.f10601d;
        if (r1Var.f10810r) {
            fE = ((s) this.f10602e).e();
            fD = 1.0f;
        } else {
            fD = r1Var.d();
            fE = r1Var.e() / 100000.0f;
        }
        return Float.valueOf(fE + fD);
    }
}
