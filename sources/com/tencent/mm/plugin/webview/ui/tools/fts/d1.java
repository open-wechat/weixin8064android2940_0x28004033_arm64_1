package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174362d;

    public d1(FTSBaseWebViewUI fTSBaseWebViewUI) {
        this.f174362d = fTSBaseWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSBaseWebViewUI fTSBaseWebViewUI = this.f174362d;
        gj4.m mVar = fTSBaseWebViewUI.f173806x0;
        if (mVar != null) {
            mVar.a0(fTSBaseWebViewUI.N9(), fTSBaseWebViewUI.L9(), fTSBaseWebViewUI.M9(), 0);
        }
    }
}
