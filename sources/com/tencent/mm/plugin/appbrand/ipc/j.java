package com.tencent.mm.plugin.appbrand.ipc;

import android.content.res.Resources;
import h90.z0;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandProcessProxyUI f73999d;

    public j(AppBrandProcessProxyUI appBrandProcessProxyUI) {
        this.f73999d = appBrandProcessProxyUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        i iVar = new i(this);
        ((z0) u0Var).getClass();
        int iE = yp3.k0.e(16777216L);
        AppBrandProcessProxyUI appBrandProcessProxyUI = this.f73999d;
        yp3.k0.k(appBrandProcessProxyUI, appBrandProcessProxyUI.getString(iE), new yp3.z(appBrandProcessProxyUI, 16777216L, iVar), true);
    }
}
