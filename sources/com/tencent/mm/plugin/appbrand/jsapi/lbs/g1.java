package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class g1 extends f1 {

    /* renamed from: v, reason: collision with root package name */
    public y0 f76640v;

    /* renamed from: w, reason: collision with root package name */
    public r11.f f76641w;

    public void r(AppBrandRuntime appBrandRuntime) {
        y0 y0Var = this.f76640v;
        if (y0Var != null) {
            y0Var.c();
        }
        if (appBrandRuntime != null && this.f76641w != null) {
            appBrandRuntime.M.c(this.f76641w);
        }
        this.f76640v = null;
        this.f76641w = null;
        this.f76633r = null;
    }
}
