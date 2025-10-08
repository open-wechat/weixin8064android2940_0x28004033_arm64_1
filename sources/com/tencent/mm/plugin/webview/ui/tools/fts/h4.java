package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.net.Uri;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.vfs.w6;
import com.tencent.xweb.WebView;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class h4 extends com.tencent.mm.plugin.webview.core.g3 {

    /* renamed from: b */
    public final g4 f174421b = new g4(this, null);

    /* renamed from: c */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174422c;

    public h4(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, v3 v3Var) {
        this.f174422c = fTSWeAppBaseWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.mm.plugin.webview.core.n1 b() {
        return this.f174421b;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.xweb.y0 f(WebView webView, com.tencent.xweb.x0 x0Var) {
        InputStream inputStreamF;
        if (x0Var == null || x0Var.getUrl() == null || !x0Var.getUrl().toString().startsWith("weixin://fts")) {
            return null;
        }
        String string = x0Var.getUrl().toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", "url=%s | thread=%d", string, Long.valueOf(Thread.currentThread().getId()));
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
}
