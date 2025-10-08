package r11;

/* loaded from: classes8.dex */
public class q extends n0 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f341437h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(f0 f0Var, long j16, Boolean bool) {
        super(j16, bool);
        this.f341437h = f0Var;
    }

    @Override // r11.n0
    public Object b() {
        f0 f0Var = this.f341437h;
        gt4.a aVarD = f0Var.d();
        x xVar = f0Var.f341396m;
        return Boolean.valueOf(aVarD == xVar && xVar.f341419f > 0);
    }
}
