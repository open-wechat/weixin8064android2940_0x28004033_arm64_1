package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174665d;

    public y0(FTSBaseWebViewUI fTSBaseWebViewUI) {
        this.f174665d = fTSBaseWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSBaseWebViewUI fTSBaseWebViewUI = this.f174665d;
        gj4.m mVar = fTSBaseWebViewUI.f173806x0;
        if (mVar != null) {
            mVar.a0(fTSBaseWebViewUI.N9(), fTSBaseWebViewUI.L9(), fTSBaseWebViewUI.M9(), 1);
        }
    }
}
