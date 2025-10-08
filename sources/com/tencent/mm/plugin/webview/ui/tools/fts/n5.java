package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.net.http.SslError;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class n5 extends com.tencent.mm.plugin.webview.core.n1 {

    /* renamed from: a */
    public final /* synthetic */ o5 f174520a;

    public n5(o5 o5Var) {
        this.f174520a = o5Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        o5 o5Var = this.f174520a;
        o5Var.f174531c.f174307y3.removeMessages(0);
        SosWebViewUI sosWebViewUI = o5Var.f174531c;
        if (sosWebViewUI.f174299q3) {
            return;
        }
        sosWebViewUI.f174307y3.sendEmptyMessageDelayed(0, 1000L);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        SosWebViewUI sosWebViewUI = this.f174520a.f174531c;
        sosWebViewUI.f174303u3 = str;
        sosWebViewUI.f174307y3.removeMessages(0);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void i(WebView webView, int i16, String str, String str2) {
        o5 o5Var = this.f174520a;
        String str3 = o5Var.f174531c.f174303u3;
        if (str3 == null || !str3.equals(str2)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosWebViewUI", "onReceivedError %d %s", Integer.valueOf(i16), str);
        SosWebViewUI sosWebViewUI = o5Var.f174531c;
        sosWebViewUI.f174302t3 = i16;
        SosWebViewUI.Z8(sosWebViewUI, "", 0);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void k(WebView webView, com.tencent.xweb.x0 x0Var, com.tencent.xweb.y0 y0Var) {
        String str;
        o5 o5Var = this.f174520a;
        String str2 = o5Var.f174531c.f174303u3;
        if (str2 == null || !str2.equals(x0Var.getUrl().toString())) {
            return;
        }
        SosWebViewUI sosWebViewUI = o5Var.f174531c;
        int i16 = y0Var.f204625c;
        sosWebViewUI.f174302t3 = i16;
        if (i16 < 400 || i16 >= 600) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosWebViewUI", "onReceivedHttpError not report %s %d", x0Var.getUrl().toString(), Integer.valueOf(o5Var.f174531c.f174302t3));
            return;
        }
        try {
            str = new String(rj.f.b(y0Var.f204628f));
        } catch (Throwable unused) {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosWebViewUI", "onReceivedHttpError %s %d %s", x0Var.getUrl().toString(), Integer.valueOf(o5Var.f174531c.f174302t3), str);
        SosWebViewUI.Z8(o5Var.f174531c, str, 0);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void l(WebView webView, com.tencent.xweb.l0 l0Var, SslError sslError) {
        o5 o5Var = this.f174520a;
        String str = o5Var.f174531c.f174303u3;
        if (str == null || !str.equals(sslError.getUrl())) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosWebViewUI", "onReceivedSslError", null);
        SosWebViewUI sosWebViewUI = o5Var.f174531c;
        sosWebViewUI.f174302t3 = -1;
        SosWebViewUI.Z8(sosWebViewUI, "", 0);
    }
}
