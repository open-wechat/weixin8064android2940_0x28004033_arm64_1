package com.tencent.mm.plugin.webview.stub;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewStubProxyUI f173481d;

    public i(WebViewStubProxyUI webViewStubProxyUI) {
        this.f173481d = webViewStubProxyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Ta(2, a3.f181960a);
        this.f173481d.finish();
    }
}
