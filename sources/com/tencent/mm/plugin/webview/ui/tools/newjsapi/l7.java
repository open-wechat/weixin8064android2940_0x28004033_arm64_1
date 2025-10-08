package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes.dex */
public final class l7 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l7 f176202d = new l7();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String str;
        String strA0;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameDetail", "OpenGameDetail", null);
        if (msg.f247333a.get("appId") == null || msg.f247333a.get("promotionId") == null) {
            env.f247399d.c(msg.f247558c, msg.f247564i + ": fail expected input", null);
            return false;
        }
        String str2 = (String) msg.f247333a.get("appId");
        String str3 = (String) msg.f247333a.get("promotionId");
        yb0.m2 m2VarA = env.a();
        if (m2VarA == null || (strA0 = ((com.tencent.mm.plugin.webview.core.q0) m2VarA).a0()) == null) {
            MMWebView mMWebView = env.f247400e;
            String url = mMWebView != null ? mMWebView.getUrl() : null;
            str = url == null ? "" : url;
        } else {
            str = strA0;
        }
        yb0.m2 m2VarA2 = env.a();
        String strW = m2VarA2 != null ? ((com.tencent.mm.plugin.webview.core.c3) m2VarA2).W(str) : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenGameDetail", "JsApiOpenGameDetail appId:%s, promotionId:%s", str2, str3);
        ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Ia(env.f247396a, strW, str, "webview", str2, str3, new k7(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 131;
    }

    @Override // gj4.q2
    public String c() {
        return "openGameDetail";
    }
}
