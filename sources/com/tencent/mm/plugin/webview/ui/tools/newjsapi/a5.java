package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class a5 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a5 f175867d = new a5();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) msg.f247333a.get("action"), -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiNotifyHotNewsFeedStatus", "notifyHotNewsFeedStatus, action:" + iO, null);
        String str = (String) msg.f247333a.get("url");
        if (iO == 0) {
            com.tencent.wechat.mm.biz.c0.f203086b.a(str, new z4(env, msg));
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiNotifyHotNewsFeedStatus", "wrong ctx", null);
        env.f247399d.c(msg.f247558c, msg.f247564i + ":fail", null);
        return false;
    }

    @Override // gj4.q2
    public int b() {
        return 522;
    }

    @Override // gj4.q2
    public String c() {
        return "notifyHotNewsFeedStatus";
    }
}
