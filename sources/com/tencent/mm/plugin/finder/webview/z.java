package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.plugin.box.webview.BoxWebView;

/* loaded from: classes6.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderWebViewHelper f128742d;

    public z(FinderWebViewHelper finderWebViewHelper) {
        this.f128742d = finderWebViewHelper;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        FinderWebViewHelper finderWebViewHelper = this.f128742d;
        BoxWebView boxWebView = finderWebViewHelper.boxWebView;
        if (boxWebView != null) {
            boxWebView.U0(null, null);
        }
        BoxWebView boxWebView2 = finderWebViewHelper.boxWebView;
        if (boxWebView2 != null) {
            boxWebView2.addJavascriptInterface(finderWebViewHelper.getWebViewEnv(), "_finderWebViewEnv");
        }
        BoxWebView boxWebView3 = finderWebViewHelper.boxWebView;
        if (boxWebView3 != null) {
            boxWebView3.Q0();
        }
        finderWebViewHelper.onInitWebViewEnd();
    }
}
