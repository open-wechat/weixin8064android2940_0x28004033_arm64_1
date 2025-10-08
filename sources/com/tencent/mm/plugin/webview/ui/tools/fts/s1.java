package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class s1 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174593a;

    public s1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174593a = fTSSOSHomeWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.y4
    public void onAnimationEnd() {
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174593a;
        fTSSOSHomeWebViewUI.X4.k(9);
        FTSSOSHomeWebViewUI.fa(fTSSOSHomeWebViewUI);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.y4
    public void onAnimationStart() {
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174593a;
        fTSSOSHomeWebViewUI.Z4++;
        fTSSOSHomeWebViewUI.wa(false);
    }
}
