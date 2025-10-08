package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;

/* loaded from: classes6.dex */
public class ca implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f173998d;

    public ca(WebViewUI webViewUI) {
        this.f173998d = webViewUI;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        this.f173998d.d7();
    }
}
