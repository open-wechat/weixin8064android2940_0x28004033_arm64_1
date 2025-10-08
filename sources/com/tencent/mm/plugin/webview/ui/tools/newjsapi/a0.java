package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.ed;
import com.tencent.mm.plugin.webview.ui.tools.tc;

/* loaded from: classes.dex */
public final class a0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f175861d = new a0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Context context = env.f247396a;
        if (context instanceof WebViewUI) {
            WebViewUI webViewUI = (WebViewUI) context;
            if (webViewUI.f173777n2 != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("key_current_info_show", false);
                ed edVar = webViewUI.f173777n2;
                edVar.getClass();
                ((rd5.t0) rd5.t0.f344539d).B(new tc(edVar, bundle));
            }
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return u51.a0.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "currentMpInfoHide";
    }
}
