package com.tencent.mm.plugin.appbrand;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public abstract class qe {
    public static Bitmap a(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime instanceof k6) {
            return ((k6) appBrandRuntime).v1();
        }
        if (!AppBrandRuntimeWCAccessible.isGame(appBrandRuntime)) {
            com.tencent.mm.plugin.appbrand.page.u2 currentPage = appBrandRuntime.d0().getCurrentPage();
            if (currentPage == null) {
                return null;
            }
            return com.tencent.mm.plugin.appbrand.page.ee.b(currentPage);
        }
        hd.p pVar = (hd.p) ((com.tencent.mm.plugin.appbrand.service.c0) appBrandRuntime.g0()).H0(hd.p.class);
        if (pVar != null) {
            return ((hd.a) pVar).y().f30030n.d();
        }
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.RuntimeRestartHelper", new hd.r(), "hy: not game service", new Object[0]);
        return null;
    }
}
