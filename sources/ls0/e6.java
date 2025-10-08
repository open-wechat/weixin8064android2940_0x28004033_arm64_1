package ls0;

/* loaded from: classes6.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f299543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f299544e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(int i16, l7 l7Var) {
        super(1);
        this.f299543d = i16;
        this.f299544e = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder("recommendNext: cancel recommend ");
        int i16 = this.f299543d;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        this.f299544e.f299793a.cancelTemplateRecommend(i16);
        return oh5.f0.f319900a;
    }
}
