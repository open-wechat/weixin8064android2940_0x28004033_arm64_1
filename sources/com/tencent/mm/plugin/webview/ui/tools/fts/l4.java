package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class l4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PreLoadWebViewUI f174497d;

    public l4(PreLoadWebViewUI preLoadWebViewUI) {
        this.f174497d = preLoadWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        PreLoadWebViewUI preLoadWebViewUI = this.f174497d;
        preLoadWebViewUI.h9();
        preLoadWebViewUI.B3 = true;
    }
}
