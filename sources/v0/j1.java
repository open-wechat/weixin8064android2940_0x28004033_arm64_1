package v0;

/* loaded from: classes10.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f377481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f377482e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f377483f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f377484g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(double d16, double d17, double d18, double d19) {
        super(1);
        this.f377481d = d16;
        this.f377482e = d17;
        this.f377483f = d18;
        this.f377484g = d19;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        return Double.valueOf(((this.f377481d + (this.f377482e * dDoubleValue)) * Math.exp(this.f377483f * dDoubleValue)) + this.f377484g);
    }
}
