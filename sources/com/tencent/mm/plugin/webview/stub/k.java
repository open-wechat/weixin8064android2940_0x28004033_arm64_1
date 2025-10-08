package com.tencent.mm.plugin.webview.stub;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class k implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewStubProxyUI f173485d;

    public k(WebViewStubProxyUI webViewStubProxyUI) {
        this.f173485d = webViewStubProxyUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.WebViewStubProxyUI", "addshortcut, user cancel", null);
        this.f173485d.finish();
    }
}
