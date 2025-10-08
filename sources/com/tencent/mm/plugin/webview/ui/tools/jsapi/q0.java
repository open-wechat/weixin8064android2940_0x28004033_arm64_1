package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public final class q0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f175219d = new q0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (kotlin.jvm.internal.o.b(com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "type"), "game")) {
            ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).p7(com.tencent.mm.plugin.appbrand.service.r5.f83595s);
        } else {
            ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ng(com.tencent.mm.plugin.appbrand.service.r5.f83595s);
        }
        env.f247399d.c(msg.f247558c, "preloadMiniProgramEnv:ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 302;
    }

    @Override // gj4.q2
    public String c() {
        return "preloadMiniProgramEnv";
    }
}
