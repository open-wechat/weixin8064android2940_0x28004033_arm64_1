package xj2;

import java.util.List;

/* loaded from: classes3.dex */
public final class b0 extends r62.p {

    /* renamed from: i */
    public final List f424102i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f424102i = ph5.c0.i(new a0(this, liveContext), new v62.n(liveContext), new v62.j(liveContext), new z(this, liveContext), new v62.o(liveContext), new v62.m(liveContext), new v62.g(liveContext), new s62.n(liveContext), new v62.c(), new v62.d(liveContext), new v62.b(liveContext));
    }

    @Override // r62.p
    public boolean C3(r62.c cgiResp) {
        kotlin.jvm.internal.o.g(cgiResp, "cgiResp");
        boolean z16 = false;
        for (r62.v vVar : this.f424102i) {
            boolean zA = vVar.a(cgiResp);
            if (!zA) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayMsgRespChain", "dealWithResp interceptor:" + vVar.getClass().getSimpleName() + " break!", null);
                return zA;
            }
            z16 = zA;
        }
        return z16;
    }

    @Override // r62.p
    public List D3() {
        return this.f424102i;
    }
}
