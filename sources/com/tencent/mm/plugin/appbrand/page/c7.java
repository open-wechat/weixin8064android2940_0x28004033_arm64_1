package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class c7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f81423d;

    public c7(f7 f7Var) {
        this.f81423d = f7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f7 f7Var = this.f81423d;
        com.tencent.mm.plugin.appbrand.performance.m.e(f7Var.H(), "Native", "WebViewInit+PageFrameLoad", "X", f7Var.F, System.currentTimeMillis(), "");
    }
}
