package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes.dex */
public final class l0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f175117d = new l0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.plugin.appbrand.service.q4 q4Var = (com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class);
        gj4.g gVar = env.f247399d;
        if (q4Var != null) {
            q4Var.Gf(gVar.getBinderID(), msg.f247559d.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME), msg.f247559d.opt("arg"));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.JsApiInvokeMiniProgramAPI", "invoke but get NULL IAppBrandServiceForWebView", null);
        }
        gVar.c(msg.f247558c, "invokeMiniProgramAPI:ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.audio.k1.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return d81.c.NAME;
    }
}
