package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.content.Intent;
import android.net.Uri;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.vfs.w6;
import com.tencent.xweb.WebView;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class e0 extends com.tencent.mm.plugin.webview.core.g3 {

    /* renamed from: b, reason: collision with root package name */
    public final c0 f174372b = new c0(this, null);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174373c;

    public e0(BaseSOSWebViewUI baseSOSWebViewUI, m mVar) {
        this.f174373c = baseSOSWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.mm.plugin.webview.core.n1 b() {
        return this.f174372b;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.mm.plugin.webview.core.d3 d() {
        return new d0(this, null);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.xweb.y0 f(WebView webView, com.tencent.xweb.x0 x0Var) {
        InputStream inputStreamF;
        if (x0Var == null || x0Var.getUrl() == null || !x0Var.getUrl().toString().startsWith("weixin://fts")) {
            return null;
        }
        String string = x0Var.getUrl().toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "url=%s | thread=%d", string, Long.valueOf(Thread.currentThread().getId()));
        try {
            inputStreamF = w6.F(Uri.parse(string).getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH));
        } catch (Exception unused) {
            inputStreamF = null;
        }
        if (inputStreamF != null) {
            return new com.tencent.xweb.y0("image/*", "utf8", inputStreamF);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean o(String url) {
        if (this.f174373c.f174289q3) {
            return true;
        }
        kotlin.jvm.internal.o.g(url, "url");
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean p(String url, Intent intent) {
        this.f174373c.aa();
        kotlin.jvm.internal.o.g(url, "url");
        return false;
    }
}
