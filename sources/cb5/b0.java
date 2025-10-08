package cb5;

/* loaded from: classes14.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ f0 f21864d;

    /* renamed from: e */
    public final /* synthetic */ bb5.g f21865e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var, bb5.g gVar) {
        super(4);
        this.f21864d = f0Var;
        this.f21865e = gVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Number) obj).floatValue();
        long j16 = ((wa5.l) obj2).f390253a;
        long j17 = ((wa5.l) obj3).f390253a;
        int iIntValue = ((Number) obj4).intValue();
        f0 f0Var = this.f21864d;
        kotlinx.coroutines.l.d(f0Var.f21910h, null, null, new a0(f0Var, j17, this.f21865e, iIntValue, fFloatValue, j16, null), 3, null);
        return oh5.f0.f319900a;
    }
}
