package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class p5 {

    /* renamed from: a */
    public final WeakReference f174549a;

    public p5(SosWebViewUI sosWebViewUI) {
        this.f174549a = null;
        this.f174549a = new WeakReference(sosWebViewUI);
    }

    @JavascriptInterface
    public void onHtmlContentReport(String str) {
        WeakReference weakReference = this.f174549a;
        if (weakReference == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosWebViewUI", "onHtmlContentReport webViewUIWeakReference is null.", null);
            return;
        }
        SosWebViewUI sosWebViewUI = (SosWebViewUI) weakReference.get();
        if (sosWebViewUI != null) {
            SosWebViewUI.Z8(sosWebViewUI, str, 0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosWebViewUI", "onHtmlContentReport tmpSosWebViewUI is null.", null);
        }
    }
}
