package v0;

/* loaded from: classes11.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f377508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f377509e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f377510f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f377511g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f377512h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(double d16, double d17, double d18, double d19, double d26) {
        super(1);
        this.f377508d = d16;
        this.f377509e = d17;
        this.f377510f = d18;
        this.f377511g = d19;
        this.f377512h = d26;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        return Double.valueOf((this.f377508d * Math.exp(this.f377509e * dDoubleValue)) + (this.f377510f * Math.exp(this.f377511g * dDoubleValue)) + this.f377512h);
    }
}
