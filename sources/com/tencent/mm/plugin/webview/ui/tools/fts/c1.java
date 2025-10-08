package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174353d;

    public c1(FTSBaseWebViewUI fTSBaseWebViewUI) {
        this.f174353d = fTSBaseWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSBaseWebViewUI fTSBaseWebViewUI = this.f174353d;
        gj4.m mVar = fTSBaseWebViewUI.f173806x0;
        if (mVar != null) {
            mVar.a0(fTSBaseWebViewUI.N9(), fTSBaseWebViewUI.L9(), fTSBaseWebViewUI.M9(), 0);
        }
    }
}
