package fn2;

/* loaded from: classes14.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f232154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f232155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, e eVar) {
        super(1);
        this.f232154d = str;
        this.f232155e = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g it = (g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ah0.v.N("FinderNetworkFlowReport_Thread", new m(it, this.f232154d, this.f232155e));
        return oh5.f0.f319900a;
    }
}
