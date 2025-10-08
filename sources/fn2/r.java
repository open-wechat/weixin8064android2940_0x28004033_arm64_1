package fn2;

/* loaded from: classes14.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f232167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f232168e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, e eVar) {
        super(1);
        this.f232167d = str;
        this.f232168e = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g result = (g) obj;
        kotlin.jvm.internal.o.g(result, "result");
        ah0.v.N("FinderNetworkFlowReport_Thread", new q(result, this.f232167d, this.f232168e));
        return oh5.f0.f319900a;
    }
}
