package com.tencent.mm.plugin.appbrand.jsapi.webview;

import c81.l0;
import c81.p0;
import c81.r1;
import c81.s1;
import c81.v0;
import com.tencent.mm.plugin.webview.WebViewTransHelper;

/* loaded from: classes6.dex */
public final class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f78943d;

    /* renamed from: e */
    public final /* synthetic */ r1 f78944e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78945f;

    /* renamed from: g */
    public final /* synthetic */ int f78946g;

    /* renamed from: h */
    public final /* synthetic */ b0 f78947h;

    public a0(boolean z16, r1 r1Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, b0 b0Var) {
        this.f78943d = z16;
        this.f78944e = r1Var;
        this.f78945f = c0Var;
        this.f78946g = i16;
        this.f78947h = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s1 controller;
        s1 controller2;
        boolean z16 = this.f78943d;
        b0 b0Var = this.f78947h;
        int i16 = this.f78946g;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f78945f;
        r1 r1Var = this.f78944e;
        if (z16) {
            if (r1Var == null || (controller2 = r1Var.getController()) == null) {
                return;
            }
            y yVar = new y(c0Var, i16, b0Var);
            v0 v0Var = (v0) controller2;
            WebViewTransHelper webViewTransHelper = v0Var.W1;
            if (webViewTransHelper == null) {
                kotlin.jvm.internal.o.o("transHelper");
                throw null;
            }
            p0 p0Var = new p0(v0Var, yVar);
            synchronized (webViewTransHelper.f171722r) {
                if (webViewTransHelper.f171712e == null) {
                    webViewTransHelper.f171723s.add(p0Var);
                    return;
                } else {
                    p0Var.invoke();
                    return;
                }
            }
        }
        if (r1Var == null || (controller = r1Var.getController()) == null) {
            return;
        }
        z zVar = new z(c0Var, i16, b0Var);
        v0 v0Var2 = (v0) controller;
        WebViewTransHelper webViewTransHelper2 = v0Var2.W1;
        if (webViewTransHelper2 == null) {
            kotlin.jvm.internal.o.o("transHelper");
            throw null;
        }
        l0 l0Var = new l0(v0Var2, zVar);
        synchronized (webViewTransHelper2.f171722r) {
            if (webViewTransHelper2.f171712e == null) {
                webViewTransHelper2.f171723s.add(l0Var);
            } else {
                l0Var.invoke();
            }
        }
    }
}
