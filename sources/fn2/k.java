package fn2;

/* loaded from: classes14.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f232125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f232127f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f232128g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f232129h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e eVar, String str, y yVar, boolean z16, h hVar) {
        super(1);
        this.f232125d = eVar;
        this.f232126e = str;
        this.f232127f = yVar;
        this.f232128g = z16;
        this.f232129h = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g result = (g) obj;
        kotlin.jvm.internal.o.g(result, "result");
        ah0.v.N("FinderNetworkFlowReport_Thread", new j(this.f232125d, result, this.f232126e, this.f232127f, this.f232128g, this.f232129h));
        return oh5.f0.f319900a;
    }
}
