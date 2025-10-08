package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class e9 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e9 f175954d = new e9();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (!rg0.j1.a()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadWebSearchPage", "[preloadWebSearchPage] preloadWebSearch", null);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        mh4.l2.o();
        ((com.tencent.mm.plugin.webview.ui.tools.liteappapi.j) ((tb0.s0) bv4.n0.c(tb0.s0.class))).aa(env.f247396a);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.media.a4.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.wa.NAME;
    }
}
