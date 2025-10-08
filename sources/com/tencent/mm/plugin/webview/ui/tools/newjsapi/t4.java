package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class t4 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t4 f176404d = new t4();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiJumpToTabFind", "jumpToTabFind", null);
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, msg.f247333a, q4.class, new r4(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 20000;
    }

    @Override // gj4.q2
    public String c() {
        return "jumpToTabFind";
    }
}
