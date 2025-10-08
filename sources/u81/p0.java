package u81;

/* loaded from: classes8.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f371398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f371399e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(boolean z16, c1 c1Var) {
        super(1);
        this.f371398d = z16;
        this.f371399e = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i16 = this.f371398d ? 4 : 2;
        g gVar = this.f371399e.f371322g;
        if (gVar != null) {
            ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.plugin.appbrand.report.d1((com.tencent.mm.plugin.appbrand.report.g1) gVar, i16, iIntValue));
        }
        this.f371399e.f371320e.f371375g.d();
        return oh5.f0.f319900a;
    }
}
