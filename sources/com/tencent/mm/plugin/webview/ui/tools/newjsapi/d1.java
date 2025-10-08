package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class d1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f175932d = new d1();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        com.tencent.mm.plugin.webview.permission.d dVarP;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        HashMap map = new HashMap();
        yb0.m2 m2VarA = env.a();
        com.tencent.mm.plugin.webview.core.q0 q0Var = m2VarA instanceof com.tencent.mm.plugin.webview.core.q0 ? (com.tencent.mm.plugin.webview.core.q0) m2VarA : null;
        map.put("currentRequestId", Integer.valueOf((q0Var == null || (dVarP = q0Var.P()) == null) ? 0 : dVarP.f173336j));
        Object obj = env.f247396a;
        if (obj instanceof com.tencent.mm.plugin.webview.core.u0) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.core.IWebViewJsApiStub");
            int intExtra = ((WebViewUI) ((com.tencent.mm.plugin.webview.core.u0) obj)).getIntent().getIntExtra("lastGetA8KeyRequestId", 0);
            if (intExtra != 0) {
                map.put("lastRequestId", Integer.valueOf(intExtra));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetContext", "privateGetContext currentRequestId=" + map.get("currentRequestId") + ", lastRequestId=" + map.get("lastRequestId"), null);
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", map);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "privateGetContext";
    }
}
