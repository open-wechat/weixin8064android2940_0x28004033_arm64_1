package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f172593d;

    public u0(e0 e0Var) {
        this.f172593d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f172593d.f172146p.evaluateJavascript("javascript:(function(){return window.getComputedStyle(document.body,null).backgroundColor})()", new t0(this));
    }
}
