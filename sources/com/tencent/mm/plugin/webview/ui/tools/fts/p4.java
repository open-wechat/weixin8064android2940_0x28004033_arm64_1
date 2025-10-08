package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class p4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PreLoadWebViewUI f174548d;

    public p4(PreLoadWebViewUI preLoadWebViewUI) {
        this.f174548d = preLoadWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        PreLoadWebViewUI preLoadWebViewUI = this.f174548d;
        if (preLoadWebViewUI.f174289q3) {
            preLoadWebViewUI.Z8();
        }
        preLoadWebViewUI.f173806x0.g0("onUiInit", preLoadWebViewUI.a9(), null);
    }
}
