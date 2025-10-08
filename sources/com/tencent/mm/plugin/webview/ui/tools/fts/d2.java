package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174363d;

    public d2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174363d = fTSSOSHomeWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174363d;
        fTSSOSHomeWebViewUI.P4 = fTSSOSHomeWebViewUI.f174189o4.getX();
        fTSSOSHomeWebViewUI.Q4 = fTSSOSHomeWebViewUI.f174189o4.getY();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "getSearchInputLayout originInputX=%s originInputY=%s", Float.valueOf(fTSSOSHomeWebViewUI.P4), Float.valueOf(fTSSOSHomeWebViewUI.Q4));
    }
}
