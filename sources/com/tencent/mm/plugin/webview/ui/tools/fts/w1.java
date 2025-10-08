package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes9.dex */
public class w1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174648d;

    public w1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174648d = fTSSOSHomeWebViewUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "redDotObserver, result is null.", null);
            return;
        }
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174648d;
        if (fTSSOSHomeWebViewUI.f174293u3 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "redDotObserver, webSearchJSApi is null.", null);
            return;
        }
        String str = aVar.f99561e;
        if (str == null || str.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "redDotObserver, redDotPath is empty.", null);
        } else {
            fTSSOSHomeWebViewUI.f174293u3.l(str);
        }
    }
}
