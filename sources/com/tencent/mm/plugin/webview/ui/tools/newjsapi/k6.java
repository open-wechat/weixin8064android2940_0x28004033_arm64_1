package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class k6 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k6 f176172d = new k6();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderLiveLottery", "OpenFinderLiveLottery", null);
        String str = (String) msg.f247333a.get("extInfo");
        if (str == null) {
            str = "";
        }
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new JsApiOpenFinderLiveLottery$OpenFinderLiveLotteryData(str), i6.class, new j6(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 419;
    }

    @Override // gj4.q2
    public String c() {
        return "openLiveLottery";
    }
}
