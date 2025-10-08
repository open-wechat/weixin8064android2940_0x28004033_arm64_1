package com.tencent.mm.plugin.webview.model;

import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class h4 {
    public static WebViewJSSDKFileItem a(int i16, String str, String str2) {
        WebViewJSSDKUpFileItem webViewJSSDKUpFileItem = new WebViewJSSDKUpFileItem();
        webViewJSSDKUpFileItem.f172720w = i16;
        webViewJSSDKUpFileItem.f172721x = str;
        webViewJSSDKUpFileItem.f172706g = str2;
        HashMap map = j5.f172926a;
        webViewJSSDKUpFileItem.f172704e = i5.a(str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = webViewJSSDKUpFileItem.f172704e;
        webViewJSSDKUpFileItem.f172708i = hu0.x1.b("jsupfile", jCurrentTimeMillis, str3, str3);
        return webViewJSSDKUpFileItem;
    }

    public static WebViewJSSDKVideoItem b(String str) {
        WebViewJSSDKVideoItem webViewJSSDKVideoItem = new WebViewJSSDKVideoItem();
        webViewJSSDKVideoItem.f172706g = str;
        HashMap map = j5.f172926a;
        webViewJSSDKVideoItem.f172704e = i5.a(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = webViewJSSDKVideoItem.f172704e;
        webViewJSSDKVideoItem.f172708i = hu0.x1.b("jsvideofile", jCurrentTimeMillis, str2, str2);
        return webViewJSSDKVideoItem;
    }

    public static WebViewJSSDKFileItem c(String str) {
        WebViewJSSDKVoiceItem webViewJSSDKVoiceItem = new WebViewJSSDKVoiceItem();
        webViewJSSDKVoiceItem.f172709m = str;
        String strOb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).ob(null, webViewJSSDKVoiceItem.f172709m, null, false);
        webViewJSSDKVoiceItem.f172706g = strOb;
        HashMap map = j5.f172926a;
        webViewJSSDKVoiceItem.f172704e = i5.a(strOb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = webViewJSSDKVoiceItem.f172704e;
        webViewJSSDKVoiceItem.f172708i = hu0.x1.b("jsupvoice", jCurrentTimeMillis, str2, str2);
        return webViewJSSDKVoiceItem;
    }

    public static WebViewJSSDKFileItem d(String str) {
        WebViewJSSDKImageItem webViewJSSDKImageItem = new WebViewJSSDKImageItem();
        webViewJSSDKImageItem.f172706g = str;
        webViewJSSDKImageItem.f172704e = i5.a(str);
        webViewJSSDKImageItem.f();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = webViewJSSDKImageItem.f172704e;
        webViewJSSDKImageItem.f172708i = hu0.x1.b("jsupimg", jCurrentTimeMillis, str2, str2);
        return webViewJSSDKImageItem;
    }

    public static WebViewJSSDKFileItem e(String str, String str2) throws Throwable {
        WebViewJSSDKImageItem webViewJSSDKImageItem = new WebViewJSSDKImageItem();
        webViewJSSDKImageItem.f172706g = str;
        webViewJSSDKImageItem.f172705f = str2;
        webViewJSSDKImageItem.f172704e = i5.a(str);
        webViewJSSDKImageItem.f();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = webViewJSSDKImageItem.f172704e;
        webViewJSSDKImageItem.f172708i = hu0.x1.b("jsupimg", jCurrentTimeMillis, str3, str3);
        return webViewJSSDKImageItem;
    }
}
