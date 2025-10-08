package com.tencent.mm.plugin.webview.luggage;

import android.net.http.SslError;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class r0 extends com.tencent.xweb.h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f172579a;

    public r0(e0 e0Var) {
        this.f172579a = e0Var;
    }

    @Override // com.tencent.xweb.h1
    public void q(WebView webView, int i16, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "onReceivedError, errCode = %d, description = %s, failingUrl = %s", Integer.valueOf(i16), str, str2);
        this.f172579a.D(i16, str, str2);
    }

    @Override // com.tencent.xweb.h1
    public void u(WebView webView, com.tencent.xweb.l0 l0Var, SslError sslError) {
        e0 e0Var = this.f172579a;
        if (e0Var.C == null) {
            e0Var.C = new com.tencent.mm.plugin.webview.ui.tools.t(e0Var.f443406d, webView);
        }
        e0Var.C.b(e0Var.u(), l0Var, sslError);
    }
}
