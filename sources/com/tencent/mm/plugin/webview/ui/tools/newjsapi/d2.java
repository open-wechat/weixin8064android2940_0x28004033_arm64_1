package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class d2 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d2 f175933d = new d2();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("extInfo");
        if (str == null) {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWCCoinBalance", "getWCCoinBalance extInfo: %s", str);
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new JsApiGetWCCoinBalance$GetWeCoinTaskData(str), a2.class, new c2(new HashMap(), "balance", "newUserDiscount", env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 407;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.wccoin.w.NAME;
    }
}
