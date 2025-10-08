package g10;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import ph5.b1;
import x25.l0;
import x25.o0;

/* loaded from: classes7.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f234972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar) {
        super(1);
        this.f234972d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        y25.b bVar = (y25.b) state.a(y25.b.class);
        z zVar = this.f234972d;
        if (bVar != null) {
            long jC = kc.c() - zVar.I3();
            m2.j("MicroMsg.ForwardReportUIC", "AfterForwardAction:costTime:" + jC + ' ', null);
            com.tencent.mm.ui.mvvm.uic.conversation.recent.b.c(Long.valueOf(zVar.f234977f), Long.valueOf(jC), bVar.f428825b, bVar.f428826c, bVar.f428827d, bVar.f428828e);
        }
        if (((o0) state.a(o0.class)) != null) {
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).yc("top_collapse_expand_btn", "view_clk", b1.d(new oh5.l("forward_sid", com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b)), 32337);
        }
        if (((y25.b) state.a(y25.b.class)) != null) {
            zVar.f234978g = 1;
        }
        return oh5.f0.f319900a;
    }
}
