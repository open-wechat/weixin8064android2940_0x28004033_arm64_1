package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.widget.RelativeLayout;

/* loaded from: classes13.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174525d;

    public o1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174525d = fTSSOSHomeWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174525d;
        if (fTSSOSHomeWebViewUI.f174189o4.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            fTSSOSHomeWebViewUI.f174252h5 = ((RelativeLayout.LayoutParams) fTSSOSHomeWebViewUI.f174189o4.getLayoutParams()).topMargin;
        }
    }
}
