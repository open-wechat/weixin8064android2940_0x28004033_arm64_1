package com.tencent.mm.plugin.webview.stub;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.app.p7;

/* loaded from: classes.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewStubProxyUI f173484d;

    public j(WebViewStubProxyUI webViewStubProxyUI) {
        this.f173484d = webViewStubProxyUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((p7) wi4.a.f392260a).g(new Intent(), this.f173484d);
    }
}
