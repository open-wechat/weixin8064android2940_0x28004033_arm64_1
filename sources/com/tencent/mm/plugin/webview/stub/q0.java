package com.tencent.mm.plugin.webview.stub;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class q0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewStubTempUI f173510d;

    public q0(WebViewStubTempUI webViewStubTempUI) {
        this.f173510d = webViewStubTempUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f173510d.finish();
    }
}
