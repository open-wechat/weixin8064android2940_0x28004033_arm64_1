package d74;

/* loaded from: classes4.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f208589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f208590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(int i16, double d16) {
        super(1);
        this.f208589d = i16;
        this.f208590e = d16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c74.d report = (c74.d) obj;
        kotlin.jvm.internal.o.g(report, "$this$report");
        report.j(this.f208589d, (int) this.f208590e);
        return oh5.f0.f319900a;
    }
}
