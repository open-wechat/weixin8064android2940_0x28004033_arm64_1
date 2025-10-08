package com.tencent.mm.plugin.appbrand;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class b5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f72353d;

    public b5(d5 d5Var) {
        this.f72353d = d5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "removeImpl, cleanupOut.run(), appId[%s]", this.f72353d.f73139d.f70470m);
        AppBrandRuntime appBrandRuntime = this.f72353d.f73139d;
        if (appBrandRuntime.U) {
            appBrandRuntime.I();
        }
        this.f72353d.f73139d.G();
        d5 d5Var = this.f72353d;
        d5Var.f73140e.f74043h.removeView(d5Var.f73139d.f70478r);
        d5 d5Var2 = this.f72353d;
        ((HashMap) d5Var2.f73140e.f74046n).remove(d5Var2.f73139d.f70470m);
        d5 d5Var3 = this.f72353d;
        d5Var3.f73140e.f74045m.remove(d5Var3.f73139d);
    }
}
