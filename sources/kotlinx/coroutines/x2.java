package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class x2 extends v2 {

    /* renamed from: h, reason: collision with root package name */
    public final b3 f293347h;

    /* renamed from: i, reason: collision with root package name */
    public final y2 f293348i;

    /* renamed from: m, reason: collision with root package name */
    public final x f293349m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f293350n;

    public x2(b3 b3Var, y2 y2Var, x xVar, Object obj) {
        this.f293347h = b3Var;
        this.f293348i = y2Var;
        this.f293349m = xVar;
        this.f293350n = obj;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return oh5.f0.f319900a;
    }

    @Override // kotlinx.coroutines.f0
    public void u(Throwable th6) {
        b3 b3Var = this.f293347h;
        x xVarW = b3Var.W(this.f293349m);
        y2 y2Var = this.f293348i;
        Object obj = this.f293350n;
        if (xVarW == null || !b3Var.g0(y2Var, xVarW, obj)) {
            b3Var.r(b3Var.B(y2Var, obj));
        }
    }
}
