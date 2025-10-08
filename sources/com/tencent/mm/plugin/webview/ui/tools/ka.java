package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;

/* loaded from: classes6.dex */
public class ka implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f175553a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f175554b;

    public ka(WebViewUI webViewUI, View view) {
        this.f175554b = webViewUI;
        this.f175553a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i16) {
        if ((i16 & 4) == 0 && this.f175554b.C) {
            WebViewUI.P6(this.f175553a, 5894);
        }
    }
}
