package com.tencent.mm.plugin.webview.stub;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes.dex */
public class r implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewStubProxyUI f173511d;

    public r(WebViewStubProxyUI webViewStubProxyUI) {
        this.f173511d = webViewStubProxyUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WebViewStubProxyUI webViewStubProxyUI = this.f173511d;
        if (webViewStubProxyUI.isFinishing()) {
            return false;
        }
        webViewStubProxyUI.finish();
        return false;
    }
}
