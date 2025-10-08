package d74;

/* loaded from: classes4.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f208614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f208615e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(int i16, double d16) {
        super(1);
        this.f208614d = i16;
        this.f208615e = d16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c74.d report = (c74.d) obj;
        kotlin.jvm.internal.o.g(report, "$this$report");
        report.j(this.f208614d, (int) this.f208615e);
        return oh5.f0.f319900a;
    }
}
