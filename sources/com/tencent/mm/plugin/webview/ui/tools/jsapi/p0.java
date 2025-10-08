package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes.dex */
public final class p0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f175207d = new p0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String strE = com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, gl.d4.COL_USERNAME);
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "appId");
        String strE3 = com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, ConstantsKinda.INTENT_LITEAPP_PATH);
        int iD = com.tencent.mm.plugin.websearch.o1.d(msg.f247333a, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
        boolean z16 = strE == null || strE.length() == 0;
        gj4.g gVar = env.f247399d;
        if (z16) {
            if (strE2 == null || strE2.length() == 0) {
                gVar.c(msg.f247558c, "predownloadMiniProgramPackage:fail invalid data", null);
                return true;
            }
        }
        ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).l4(strE, strE2, strE3, iD);
        gVar.c(msg.f247558c, "predownloadMiniProgramPackage:ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return ua.NAME;
    }
}
