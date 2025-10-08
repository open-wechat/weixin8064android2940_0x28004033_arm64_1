package com.tencent.mm.plugin.appbrand.page;

import android.webkit.WebChromeClient;

/* loaded from: classes6.dex */
public class l9 implements WebChromeClient.CustomViewCallback {

    /* renamed from: a */
    public final /* synthetic */ WebChromeClient.CustomViewCallback f81739a;

    /* renamed from: b */
    public final /* synthetic */ m9 f81740b;

    public l9(m9 m9Var, WebChromeClient.CustomViewCallback customViewCallback) {
        this.f81740b = m9Var;
        this.f81739a = customViewCallback;
    }

    @Override // android.webkit.WebChromeClient.CustomViewCallback
    public void onCustomViewHidden() {
        m9 m9Var = this.f81740b;
        if (m9Var.f81784a.s()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "WebChromeClient leaveFullscreen", null);
            m9Var.f81784a.m();
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.f81739a;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }
}
