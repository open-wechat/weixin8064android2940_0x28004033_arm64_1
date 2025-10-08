package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.xweb.WebView;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class k extends com.tencent.mm.plugin.webview.core.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f177194a;

    public k(WeakReference commWebView) {
        kotlin.jvm.internal.o.g(commWebView, "commWebView");
        this.f177194a = commWebView;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void a(WebView webView, String str, boolean z16) {
        o1 o1Var;
        WeakReference weakReference = this.f177194a;
        if (weakReference == null || (o1Var = (o1) weakReference.get()) == null) {
            return;
        }
        ((n4) o1Var).g(webView, str, z16);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void b(WebView webView, String str) {
        o1 o1Var;
        WeakReference weakReference = this.f177194a;
        if (weakReference == null || (o1Var = (o1) weakReference.get()) == null) {
            return;
        }
        ((n4) o1Var).o(webView, str);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        o1 o1Var;
        WeakReference weakReference = this.f177194a;
        if (weakReference == null || (o1Var = (o1) weakReference.get()) == null) {
            return;
        }
        ((n4) o1Var).p(webView, str);
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        o1 o1Var;
        WeakReference weakReference = this.f177194a;
        if (weakReference == null || (o1Var = (o1) weakReference.get()) == null) {
            return;
        }
        ((n4) o1Var).q(webView, str);
    }
}
