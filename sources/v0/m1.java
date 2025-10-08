package v0;

/* loaded from: classes10.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f377520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f377521e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f377522f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f377523g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(double d16, double d17, double d18, double d19) {
        super(1);
        this.f377520d = d16;
        this.f377521e = d17;
        this.f377522f = d18;
        this.f377523g = d19;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        double d16 = this.f377520d;
        double d17 = this.f377521e;
        double dExp = d16 * d17 * Math.exp(d17 * dDoubleValue);
        double d18 = this.f377522f;
        double d19 = this.f377523g;
        return Double.valueOf(dExp + (d18 * d19 * Math.exp(d19 * dDoubleValue)));
    }
}
