package com.tencent.mm.plugin.webview.core;

import android.content.Intent;
import com.tencent.xweb.WebView;
import wq4.sz2;

/* loaded from: classes6.dex */
public abstract class g3 {

    /* renamed from: a */
    public q0 f171813a;

    public int a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return -1;
    }

    public n1 b() {
        return null;
    }

    public final q0 c() {
        q0 q0Var = this.f171813a;
        if (q0Var != null) {
            return q0Var;
        }
        kotlin.jvm.internal.o.o("controller");
        throw null;
    }

    public d3 d() {
        return null;
    }

    public int e() {
        return -1;
    }

    public com.tencent.xweb.y0 f(WebView webview, com.tencent.xweb.x0 request) {
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        return null;
    }

    public boolean g(WebView webview, int i16, String description, String failingUrl) {
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(failingUrl, "failingUrl");
        return false;
    }

    public void h() {
    }

    public boolean i() {
        return false;
    }

    public boolean j(String url, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        return false;
    }

    public boolean k(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return true;
    }

    public boolean l(int i16, String reqUrl, sz2 resp) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(resp, "resp");
        return false;
    }

    public boolean m(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return false;
    }

    public boolean p(String url, Intent intent) {
        kotlin.jvm.internal.o.g(url, "url");
        return false;
    }

    public f3 q(WebView webView, com.tencent.xweb.x0 request) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(request, "request");
        return new f3(false, false);
    }

    public f3 r(WebView webView, String url) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(url, "url");
        return new f3(false, false);
    }

    public boolean s(int i16, boolean z16, String reqUrl, String fullUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u() {
        return false;
    }
}
