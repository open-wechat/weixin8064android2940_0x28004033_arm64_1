package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.xweb.WebView;

/* loaded from: classes13.dex */
public class g4 extends com.tencent.mm.plugin.webview.core.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h4 f174409a;

    public g4(h4 h4Var, v3 v3Var) {
        this.f174409a = h4Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "onPageFinished %s", str);
        h4 h4Var = this.f174409a;
        h4Var.f174422c.showOptionMenu(false);
        FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = h4Var.f174422c;
        if (fTSWeAppBaseWebViewUI.f174277o4 == null || fTSWeAppBaseWebViewUI.D3) {
            return;
        }
        fTSWeAppBaseWebViewUI.getClass();
        h4Var.f174422c.f174277o4.getFtsEditText().d();
        h4Var.f174422c.hideVKB();
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "onPageStarted %s", str);
        h4 h4Var = this.f174409a;
        h4Var.f174422c.showOptionMenu(false);
        FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = h4Var.f174422c;
        q35.y yVar = fTSWeAppBaseWebViewUI.f174277o4;
        if (yVar != null && !fTSWeAppBaseWebViewUI.D3) {
            yVar.getFtsEditText().d();
            fTSWeAppBaseWebViewUI.hideVKB();
        }
        mh4.e3.f(fTSWeAppBaseWebViewUI.f174282t4, 1);
        mh4.e3.g(fTSWeAppBaseWebViewUI.f174282t4, 1, 0, 0, "");
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void i(WebView webView, int i16, String str, String str2) {
        if (str2 != null) {
            h4 h4Var = this.f174409a;
            if (str2.equals(h4Var.f174422c.t7())) {
                mh4.e3.f(h4Var.f174422c.f174282t4, 16);
            }
        }
    }
}
