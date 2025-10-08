package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class r1 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174577a;

    public r1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174577a = fTSSOSHomeWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.y4
    public void onAnimationEnd() {
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174577a;
        fTSSOSHomeWebViewUI.X4.k(4);
        FTSSOSHomeWebViewUI.fa(fTSSOSHomeWebViewUI);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.y4
    public void onAnimationStart() {
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174577a;
        fTSSOSHomeWebViewUI.Z4++;
        fTSSOSHomeWebViewUI.wa(false);
    }
}
