package a1;

/* loaded from: classes12.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f268e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(f1 f1Var, s sVar) {
        super(0);
        this.f267d = f1Var;
        this.f268e = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        float fD;
        float fE;
        f1 f1Var = this.f267d;
        if (f1Var.f206o) {
            fE = ((u) this.f268e).e();
            fD = 1.0f;
        } else {
            fD = f1Var.d();
            fE = f1Var.e() / 100000.0f;
        }
        return Float.valueOf(fE + fD);
    }
}
