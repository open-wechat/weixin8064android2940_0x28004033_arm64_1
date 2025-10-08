package fe2;

import com.tencent.mm.plugin.finder.live.plugin.fg0;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.plugin.oh0;

/* loaded from: classes3.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228330d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xi0.a f228331e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(l5 l5Var, xi0.a aVar) {
        super(0);
        this.f228330d = l5Var;
        this.f228331e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228330d;
        oh0 oh0Var = l5Var.f228166h;
        if (oh0Var != null) {
            oh0Var.K0(0);
        }
        h90 h90Var = l5Var.f228163g;
        if (h90Var != null) {
            h90Var.K0(8);
        }
        h90 h90Var2 = l5Var.f228163g;
        if (h90Var2 != null) {
            h90Var2.E1(true);
        }
        fg0 fg0Var = l5Var.f228176k0;
        if (fg0Var != null) {
            fg0Var.t1();
        }
        xi0.a aVar = this.f228331e;
        Integer num = aVar.f423943k;
        if (num != null && num.intValue() == 1) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Xd((yc2.p0) mVarC, yc2.a4.f433740i, yc2.o2.f434191f, 0, 4, null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_anchor_pass_link_event", l5Var.f389183c, ph5.b1.d(new oh5.l("link_type", 1)), 25561);
        } else {
            Integer num2 = aVar.f423943k;
            if (num2 != null && num2.intValue() == 2) {
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0.Xd((yc2.p0) mVarC2, yc2.a4.f433740i, yc2.o2.f434192g, 0, 4, null);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_anchor_pass_link_event", l5Var.f389183c, ph5.b1.d(new oh5.l("link_type", 1)), 25561);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "onAcceptLinkMicSelf CDN invalid micType:" + num2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
