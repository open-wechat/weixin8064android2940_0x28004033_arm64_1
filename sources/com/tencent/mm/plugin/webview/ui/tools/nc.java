package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.xweb.WebView;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class nc extends com.tencent.mm.plugin.webview.core.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pc f175815a;

    public nc(pc pcVar, WebViewUI.AnonymousClass1 anonymousClass1) {
        this.f175815a = pcVar;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void a(WebView webView, String str, boolean z16) {
        pc pcVar = this.f175815a;
        pcVar.f176595d.P2.a();
        WebViewUI webViewUI = pcVar.f176595d;
        if (webViewUI.f173783p2 != null && com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) && str != null && !str.startsWith("data:text/html;charset=utf-8")) {
            webViewUI.f173783p2.e2("rawUrl", str);
            com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar = webViewUI.f173783p2;
            wVar.A1().f87674g = str;
            wVar.G0();
        }
        if (webViewUI.f173786q2 != null && com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) && str != null && !str.startsWith("data:text/html;charset=utf-8")) {
            webViewUI.f173786q2.e2("rawUrl", str);
        }
        if (webViewUI.f173801v2 != null && com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) && str != null && !str.startsWith("data:text/html;charset=utf-8")) {
            webViewUI.f173801v2.C.set(1, str);
        }
        webViewUI.P8(str);
        webViewUI.w8(webViewUI.f8());
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void b(WebView webView, String str) throws InterruptedException {
        View viewJ;
        Intent intent;
        pc pcVar = this.f175815a;
        ed edVar = pcVar.f176595d.f173777n2;
        edVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "onWebViewPageCommitVisible, url:%s", str);
        jc0.i iVar = (jc0.i) bv4.n0.c(jc0.i.class);
        WebViewUI webViewUI = edVar.f174070e;
        ((hc0.i) iVar).getClass();
        Integer numValueOf = (webViewUI == null || (intent = webViewUI.getIntent()) == null) ? null : Integer.valueOf(intent.getIntExtra("pay_report_scene", 0));
        if (numValueOf != null && numValueOf.intValue() == 1) {
            kotlin.jvm.internal.o.e(webViewUI, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            androidx.appcompat.app.b supportActionBar = webViewUI.getSupportActionBar();
            if (supportActionBar != null && (viewJ = supportActionBar.j()) != null) {
                viewJ.findViewById(R.id.f39223fq);
            }
        }
        edVar.f174073h = str;
        WebViewUI.O6(pcVar.f176595d, webView, str);
        WebViewUI webViewUI2 = pcVar.f176595d;
        webViewUI2.P2.f(webViewUI2.l7());
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) throws InterruptedException {
        pc pcVar = this.f175815a;
        com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar = pcVar.f176595d.f173783p2;
        WebViewUI webViewUI = pcVar.f176595d;
        if (wVar != null && com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) && str != null && !str.startsWith("data:text/html;charset=utf-8")) {
            webViewUI.f173783p2.e2("rawUrl", str);
            com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar2 = webViewUI.f173783p2;
            wVar2.A1().f87674g = str;
            wVar2.G0();
        }
        if (webViewUI.f173786q2 != null && com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) && str != null && !str.startsWith("data:text/html;charset=utf-8")) {
            webViewUI.f173786q2.e2("rawUrl", str);
        }
        if (webViewUI.f173801v2 != null && com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) && str != null && !str.startsWith("data:text/html;charset=utf-8")) {
            webViewUI.f173801v2.C.set(1, str);
        }
        webViewUI.P8(str);
        if (!webViewUI.N1) {
            webViewUI.N1 = true;
            webViewUI.f173752d2.b().f172942a = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onPageFinished, old title = %s, new title = %s, fixedTitle = %b, showTitle = %b, loadUrl = %s", webViewUI.getMMTitle(), webViewUI.f173760g.getTitle(), Boolean.valueOf(webViewUI.f173754e), Boolean.valueOf(webViewUI.T), webViewUI.C1.f171928y);
        webViewUI.P2.f(webViewUI.l7());
        webViewUI.setProgressBarIndeterminateVisibility(false);
        webViewUI.f173776n.a();
        ed edVar = webViewUI.f173777n2;
        if (edVar != null && !edVar.f174066a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "onWebViewPageFinished, url:%s", str);
            edVar.f174073h = str;
        }
        com.tencent.mm.plugin.webview.core.u3 u3Var = com.tencent.mm.plugin.webview.core.u3.f171966a;
        if (!com.tencent.mm.sdk.platformtools.x8.D0(com.tencent.mm.pluginsdk.ui.tools.c9.a(str), com.tencent.mm.pluginsdk.ui.tools.c9.a(webViewUI.Z2))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onPageFinished  checkWeixinReady:" + str, null);
            WebViewUI.O6(webViewUI, webView, str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onPageFinished no need checkWeixinReady again:" + str, null);
        }
        webViewUI.j8(webView, str);
        rk4.g gVar = webViewUI.f173758f2;
        if (gVar == null || !gVar.a()) {
            return;
        }
        webViewUI.f173758f2.f346804a = true;
        String strL7 = com.tencent.mm.sdk.platformtools.x8.K0(webViewUI.C1.f171928y) ? webViewUI.l7() : webViewUI.C1.f171928y;
        String str2 = (String) ((HashMap) webViewUI.f173758f2.f346808e).get(strL7);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        webViewUI.f173758f2.c(webViewUI, strL7, webViewUI.t7(), str2);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        pc pcVar = this.f175815a;
        WebViewUI webViewUI = pcVar.f176595d;
        if (!webViewUI.V2) {
            webViewUI.f173764h2.w();
        }
        pcVar.f176595d.P2.a();
        pcVar.f176595d.P2.f(str);
        pcVar.f176595d.setProgressBarIndeterminateVisibility(false);
        WebViewUI webViewUI2 = pcVar.f176595d;
        webViewUI2.f173764h2.z(str, webViewUI2.getIntent());
        pcVar.f176595d.D8(true, false);
        ed edVar = pcVar.f176595d.f173777n2;
        if (edVar != null && !edVar.f174066a) {
            edVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "onWebViewPageStart, url:%s", str);
            edVar.f174073h = str;
            edVar.l();
            edVar.n();
        }
        WebViewUI webViewUI3 = pcVar.f176595d;
        webViewUI3.U1 = 0;
        webViewUI3.D = false;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void i(WebView webView, int i16, String str, String str2) {
        this.f175815a.f176595d.f173764h2.G = false;
    }
}
