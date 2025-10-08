package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BaseSOSWebViewUI f174351d;

    public c(BaseSOSWebViewUI baseSOSWebViewUI) {
        this.f174351d = baseSOSWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174351d;
        if (baseSOSWebViewUI.e9() != null) {
            baseSOSWebViewUI.b9(new b(this));
        }
    }
}
