package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes6.dex */
public final class p4 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p4 f176320d = new p4();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHideBizCustomSharePanel", "hideBizCustomSharePanel", null);
        Context context = env.f247396a;
        boolean z16 = context instanceof WebViewUI;
        gj4.g gVar = env.f247399d;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHideBizCustomSharePanel", "hideBizCustomSharePanel fail, webview ui is null", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, webview ui is null", null);
            return true;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        com.tencent.mm.plugin.webview.ui.tools.a6 a6Var = ((WebViewUI) context).f173764h2;
        if (a6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHideBizCustomSharePanel", "hideBizCustomSharePanel fail, menuHelper is null", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, menuHelper is null", null);
            return true;
        }
        com.tencent.mm.plugin.webview.ui.tools.w3 w3Var = a6Var.f173855u;
        w3Var.f176822f = false;
        yt.n2 n2Var = w3Var.f176823g;
        if (n2Var != null) {
            ((el1.d) ((oh5.n) ((cl1.m) n2Var).f24635d).getValue()).f();
        }
        gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 345;
    }

    @Override // gj4.q2
    public String c() {
        return "hideBizCustomSharePanel";
    }
}
