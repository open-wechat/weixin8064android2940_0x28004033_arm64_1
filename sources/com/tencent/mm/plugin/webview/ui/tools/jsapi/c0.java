package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public final class c0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f174901d = new c0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPasteboardContent", "do get pasteboard content: handleMsg", null);
        env.f247399d.c(msg.f247558c, msg.f247564i + ":fail nocontent", ph5.q0.f327432d);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 364;
    }

    @Override // gj4.q2
    public String c() {
        return "getPasteboardContent";
    }
}
