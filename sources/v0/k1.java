package v0;

/* loaded from: classes10.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f377489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f377490e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f377491f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(double d16, double d17, double d18) {
        super(1);
        this.f377489d = d16;
        this.f377490e = d17;
        this.f377491f = d18;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        double d16 = this.f377490e;
        double d17 = dDoubleValue * d16;
        return Double.valueOf(((this.f377489d * (1 + d17)) + (this.f377491f * d16)) * Math.exp(d17));
    }
}
