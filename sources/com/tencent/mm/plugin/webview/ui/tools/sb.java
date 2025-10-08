package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class sb implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176701d;

    public sb(WebViewUI webViewUI) {
        this.f176701d = webViewUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WebViewUI webViewUI = this.f176701d;
        webViewUI.W1 = true;
        m7.f175628i.a();
        com.tencent.mm.plugin.webview.model.p5.a(webViewUI.l7(), 1);
        webViewUI.finish();
    }
}
