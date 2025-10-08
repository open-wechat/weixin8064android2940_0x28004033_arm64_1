package com.tencent.luggage.sdk.jsapi.component.service;

import android.webkit.JavascriptInterface;
import wq4.gr6;

/* loaded from: classes8.dex */
public class m1 {

    /* renamed from: a */
    public com.tencent.mm.plugin.appbrand.debugger.g1 f28985a;

    public m1(x xVar) {
    }

    @JavascriptInterface
    public void sendCustomMessage(String str, String str2) {
        com.tencent.mm.plugin.appbrand.debugger.g1 g1Var = this.f28985a;
        if (g1Var != null) {
            com.tencent.mm.plugin.appbrand.debugger.n1 n1Var = g1Var.f73329h;
            n1Var.getClass();
            gr6 gr6Var = new gr6();
            gr6Var.f400238d = str;
            gr6Var.f400239e = str2;
            n1Var.h(com.tencent.mm.plugin.appbrand.debugger.y1.e(gr6Var, n1Var.f73381b, "customMessage"));
        }
    }

    @JavascriptInterface
    public void sendMessage(String str, String str2) {
    }
}
