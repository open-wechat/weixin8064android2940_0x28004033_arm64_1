package com.tencent.xweb;

import android.graphics.Bitmap;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;

/* loaded from: classes6.dex */
public class s0 {
    public View a() {
        return null;
    }

    public boolean b(ConsoleMessage consoleMessage) {
        return false;
    }

    public boolean c(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        return false;
    }

    public boolean d() {
        return false;
    }

    public void e(Bitmap bitmap) {
    }

    public void f() {
    }

    public void g(String str, GeolocationPermissions.Callback callback) {
        callback.invoke(str, true, true);
    }

    public void h() {
    }

    public boolean i(WebView webView, String str, String str2, z zVar) {
        return false;
    }

    public boolean j(WebView webView, String str, String str2, z zVar) {
        return false;
    }

    public boolean k(WebView webView, String str, String str2, String str3, y yVar) {
        return false;
    }

    public void l(PermissionRequest permissionRequest) {
        permissionRequest.deny();
    }

    public void m(PermissionRequest permissionRequest) {
    }

    public void n(WebView webView, int i16) {
    }

    public void o(WebView webView, String str) {
    }

    public void p(View view, WebChromeClient.CustomViewCallback customViewCallback) {
    }

    public boolean q(WebView webView, ValueCallback valueCallback, r0 r0Var) {
        return false;
    }

    public void r(ValueCallback valueCallback, String str, String str2) {
        valueCallback.onReceiveValue(null);
    }
}
