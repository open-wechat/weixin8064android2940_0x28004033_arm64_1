package ho1;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f263640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f263641f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f263642g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(long j16, long j17, long j18, long j19) {
        super(1);
        this.f263639d = j16;
        this.f263640e = j17;
        this.f263641f = j18;
        this.f263642g = j19;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (wk5.i0.w(it, "1:", false)) {
            return "1:" + (this.f263639d + this.f263640e);
        }
        if (wk5.i0.w(it, "2:", false)) {
            return "2:" + this.f263641f;
        }
        if (!wk5.i0.w(it, "3:", false)) {
            return it;
        }
        return "3:" + this.f263642g;
    }
}
