package d74;

/* loaded from: classes4.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f208646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f208647e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f208648f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(int i16, long j16, long j17) {
        super(1);
        this.f208646d = i16;
        this.f208647e = j16;
        this.f208648f = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c74.d report = (c74.d) obj;
        kotlin.jvm.internal.o.g(report, "$this$report");
        report.x(this.f208646d, this.f208647e, this.f208648f);
        return oh5.f0.f319900a;
    }
}
