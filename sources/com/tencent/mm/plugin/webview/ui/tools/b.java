package com.tencent.mm.plugin.webview.ui.tools;

import android.graphics.Bitmap;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class b extends com.tencent.xweb.h1 {

    /* renamed from: a */
    public final /* synthetic */ ContactQZoneWebView f173877a;

    public b(ContactQZoneWebView contactQZoneWebView) {
        this.f173877a = contactQZoneWebView;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        if (str.startsWith("weixin://viewimage/")) {
            this.f173877a.Z8(str);
            webView.stopLoading();
        } else if (!str.startsWith("weixinping://iframe") && !str.startsWith("weixinpreinject://iframe")) {
            webView.loadUrl(str);
        }
        return true;
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        boolean zStartsWith = str.startsWith("weixin://viewimage/");
        ContactQZoneWebView contactQZoneWebView = this.f173877a;
        if (zStartsWith) {
            contactQZoneWebView.Z8(str);
            webView.stopLoading();
        } else if (str.equals(contactQZoneWebView.f173531s3)) {
            com.tencent.mm.sdk.platformtools.x8.b1(contactQZoneWebView, str);
            webView.stopLoading();
        }
    }
}
