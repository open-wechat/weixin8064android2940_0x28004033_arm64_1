package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174671d;

    public y3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI) {
        this.f174671d = fTSWeAppBaseWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = this.f174671d;
        gj4.m mVar = fTSWeAppBaseWebViewUI.f173806x0;
        if (mVar != null) {
            mVar.a0(fTSWeAppBaseWebViewUI.N9(), fTSWeAppBaseWebViewUI.L9(), fTSWeAppBaseWebViewUI.M9(), 0);
        }
    }
}
