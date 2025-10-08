package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f76681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f76682e;

    public u0(y0 y0Var, AppBrandRuntime appBrandRuntime) {
        this.f76682e = y0Var;
        this.f76681d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        y0 y0Var = this.f76682e;
        Runnable runnable = y0Var.f76698d;
        if (runnable != null) {
            y0Var.f76697c.removeCallbacks(runnable);
            y0Var.f76698d = null;
        }
        if (y0Var.f76696b != null) {
            y0Var.f76695a = System.currentTimeMillis();
        } else {
            y0Var.f76696b = cb1.c.a(this.f76681d).i(cb1.d.LBS);
            y0Var.f76695a = System.currentTimeMillis();
        }
    }
}
