package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class h0 extends jj4.a {

    /* renamed from: d */
    public static final h0 f176080d = new h0();

    /* renamed from: e */
    public static String f176081e;

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        com.tencent.mm.plugin.webview.core.c3 c3Var;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Context context = env.f247396a;
        if ((context instanceof WebViewUI) && (c3Var = ((WebViewUI) context).C1) != null) {
            Iterator it = c3Var.W.iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.webview.core.g3) it.next()).n();
            }
        }
        f176081e = msg.f247558c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDoAuthCurrentUrl", "SPA-Trace, JsApiDoAuthCurrentUrl call", null);
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 397;
    }

    @Override // gj4.q2
    public String c() {
        return "doAuthCurrentUrl";
    }
}
