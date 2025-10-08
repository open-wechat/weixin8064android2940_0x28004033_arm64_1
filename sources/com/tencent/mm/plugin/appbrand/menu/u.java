package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.gk;
import qw2.r1;
import tw4.g4;

/* loaded from: classes8.dex */
public final class u extends ba1.a {
    static {
        new q(null);
    }

    public u() {
        super(32);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        if (!AppBrandRuntimeWCAccessible.d(pageView) || str == null || !jb1.c.a(pageView.T1())) {
            m2.j("MicroMsg.MenuDelegateGameLive", "gameLive is not permitted according to the configuration from back", null);
            return;
        }
        if (x8.y(pageView.T1().l2(false).Uc("gameLive"), false)) {
            ((qw2.v0) ((r1) bv4.n0.c(r1.class))).getClass();
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276140e, null, 0, null, 14, null), j20.q.class, null);
            Boolean boolFa = ((j20.u) ((j20.x) bv4.n0.c(j20.x.class))).fa(str, pageView.T1().a0().f72851g);
            m2.j("MicroMsg.MenuDelegateGameLive", "show the gameLive menu, isLiving:" + boolFa + ", 1 is finish 0 is start", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            qw2.v0 v0Var = (qw2.v0) ((r1) bv4.n0.c(r1.class));
            v0Var.f340656n = 5;
            v0Var.f340657o = jCurrentTimeMillis;
            ((qw2.v0) ((r1) bv4.n0.c(r1.class))).fa(1);
            if (g4Var != null) {
                kotlin.jvm.internal.o.d(boolFa);
                g4Var.n(this.f13712a, context.getString(boolFa.booleanValue() ? R.string.a25 : R.string.a28), gk.e(context, R.raw.finder_icon_live, is4.a.d(context, R.color.pv)), is4.a.d(context, R.color.pv));
            }
        } else {
            m2.j("MicroMsg.MenuDelegateGameLive", "gameLive is not permitted due to the develop_config", null);
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        ((qw2.v0) ((r1) bv4.n0.c(r1.class))).fa(2);
        com.tencent.mm.plugin.appbrand.report.s0.e(pageView.getAppId(), pageView.e1(), 49, "", x8.i1(), 1, 0);
        if (str == null) {
            return;
        }
        Boolean boolFa = ((j20.u) ((j20.x) bv4.n0.c(j20.x.class))).fa(str, pageView.T1().a0().f72851g);
        kotlin.jvm.internal.o.d(boolFa);
        if (boolFa.booleanValue()) {
            m2.j("MicroMsg.MenuDelegateGameLive", "click the gameLive menu, isLiving:" + boolFa + ", 1 is exitGameLive 0 is send event", null);
            r1 r1Var = (r1) bv4.n0.c(r1.class);
            String appId = pageView.getAppId();
            int i16 = pageView.T1().a0().f72851g;
            s[] sVarArr = s.f81025d;
            ((qw2.v0) r1Var).da(appId, i16, context, 1, null);
            return;
        }
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        if (o2.INSTANCE.S) {
            m2.j("MicroMsg.MenuDelegateGameLive", "is voip talking", null);
            com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var2.g(is4.a.r(context, R.string.a0x));
            r1Var2.l(null);
            r1Var2.a(true);
            r1Var2.o();
            return;
        }
        if (!(p41.b.f324142a.a().length == 0)) {
            m2.j("MicroMsg.MenuDelegateGameLive", "is using camera", null);
            com.tencent.mm.ui.widget.dialog.r1 r1Var3 = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var3.g(is4.a.r(context, R.string.a0w));
            r1Var3.l(null);
            r1Var3.a(true);
            r1Var3.o();
            return;
        }
        r rVar = new r();
        t[] tVarArr = t.f81028d;
        rVar.t(ph5.b1.d(new oh5.l("event", 4)));
        rVar.v((com.tencent.mm.plugin.appbrand.service.c0) pageView.T1().f70473p, pageView.getComponentId());
        rVar.m();
        com.tencent.mm.plugin.appbrand.report.s0.e(str, pageView.e1(), 49, "", x8.i1(), 1, 0);
    }
}
