package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class i2 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171821a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMWebView f171822b;

    public i2(c3 c3Var, MMWebView mMWebView) {
        this.f171821a = c3Var;
        this.f171822b = mMWebView;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://viewimage/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        c3 c3Var = this.f171821a;
        kotlin.jvm.internal.o.g(url, "url");
        try {
            if (!c3Var.e0().isSDCardAvailable()) {
                c3Var.e0().Qe(2, null, c3Var.V());
                return true;
            }
            String strSubstring = url.substring(19);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            c3Var.f171776y1 = strSubstring;
            com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "viewimage currentUrl :" + c3Var.f171776y1, null);
            c3Var.C1.getClass();
            z8.i(this.f171822b, "weixin://private/gethtml/", "'<head>' + document.getElementsByTagName('head')[0].innerHTML + '</head><body>' + document.getElementsByTagName('body')[0].innerHTML + '</body>'", c3Var.f171777z1);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "edw handleUrl, ex = " + e16.getMessage(), null);
            return false;
        }
    }
}
