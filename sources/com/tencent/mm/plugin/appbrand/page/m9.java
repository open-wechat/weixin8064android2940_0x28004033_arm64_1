package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import java.util.Locale;

/* loaded from: classes6.dex */
public class m9 extends com.tencent.xweb.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p9 f81784a;

    public m9(p9 p9Var) {
        this.f81784a = p9Var;
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        q9 q9Var;
        if (consoleMessage == null || (q9Var = this.f81784a.f81898v) == null || q9Var.f81936a == null) {
            return false;
        }
        je.m.a(consoleMessage, "Luggage.AppBrandWebViewClient" + String.format(Locale.ENGLISH, ":page[%s %s]", q9Var.f81936a.getAppId(), q9Var.f81936a.e1()), true);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean c(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandWebView", "WebChromeClient onEnterFullscreen", null);
        p9 p9Var = this.f81784a;
        if (!p9Var.isXWalkKernel()) {
            return false;
        }
        nb1.k kVar = p9Var.f81899w;
        if (kVar == null) {
            return true;
        }
        kVar.b(new l9(this, customViewCallback));
        return true;
    }

    @Override // com.tencent.xweb.s0
    public boolean d() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandWebView", "WebChromeClient onExitFullscreen", null);
        return this.f81784a.isXWalkKernel();
    }

    @Override // com.tencent.xweb.s0
    public void h() {
        try {
            nb1.k kVar = this.f81784a.f81899w;
            if (kVar != null) {
                kVar.g();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWebView", "onHideCustomView error " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.xweb.s0
    public void p(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        p9 p9Var = this.f81784a;
        try {
            nb1.k kVar = p9Var.f81899w;
            if (kVar != null) {
                kVar.e(view, 90);
                p9Var.f81899w.b(customViewCallback);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandWebView", "onShowCustomView error " + e16.getMessage(), null);
        }
    }
}
