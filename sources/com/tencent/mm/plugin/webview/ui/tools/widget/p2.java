package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class p2 extends o2 {

    /* renamed from: e */
    public final t1 f177328e;

    public p2(MMWebView mMWebView, t1 t1Var) {
        super((MMWebViewWithJsApi) mMWebView);
        this.f177328e = t1Var;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.o2, com.tencent.xweb.s0
    public void o(WebView webView, String str) {
        t1 t1Var = this.f177328e;
        if (t1Var != null) {
            rt0.f fVar = (rt0.f) t1Var;
            fVar.getClass();
            fVar.f349406a.runOnUiThread(new rt0.e(fVar, str));
        }
    }
}
