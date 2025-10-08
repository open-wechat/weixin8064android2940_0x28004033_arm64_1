package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes7.dex */
public abstract class mc {
    public static final wj.e a(gj4.j jVar) {
        com.tencent.mm.plugin.webview.core.c3 c3Var;
        com.tencent.mm.plugin.webview.ui.tools.s4 s4Var;
        Context context = jVar.f247396a;
        WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
        Object obj = (webViewUI == null || (c3Var = webViewUI.C1) == null || (s4Var = c3Var.W0) == null) ? null : s4Var.f176686a;
        if (obj instanceof wj.e) {
            return (wj.e) obj;
        }
        return null;
    }
}
