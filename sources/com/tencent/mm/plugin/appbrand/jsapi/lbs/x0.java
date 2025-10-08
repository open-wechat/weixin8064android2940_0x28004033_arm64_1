package com.tencent.mm.plugin.appbrand.jsapi.lbs;

/* loaded from: classes8.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f76694d;

    public x0(y0 y0Var) {
        this.f76694d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f76694d;
        Runnable runnable = y0Var.f76698d;
        if (runnable != null) {
            y0Var.f76697c.removeCallbacks(runnable);
            y0Var.f76698d = null;
        }
        cb1.w0 w0Var = y0Var.f76696b;
        if (w0Var != null) {
            w0Var.dismiss();
            y0Var.f76696b = null;
        }
    }
}
