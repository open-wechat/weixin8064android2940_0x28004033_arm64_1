package l52;

import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class w extends m4 {

    /* renamed from: v, reason: collision with root package name */
    public final a0 f296008v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 finderPageAdapter) {
        super(finderPageAdapter);
        kotlin.jvm.internal.o.g(finderPageAdapter, "finderPageAdapter");
        this.f296008v = finderPageAdapter;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        this.f87783u = false;
        m2.j("MicroMsg.FinderContentFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent", null);
        this.f87776n.q(false);
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void g0() {
        A1().f87672e = -1;
        A1().f87676i = "";
        G0();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String floatBallKey) {
        kotlin.jvm.internal.o.g(floatBallKey, "floatBallKey");
        super.x(i16, floatBallKey);
        U1(1);
    }
}
