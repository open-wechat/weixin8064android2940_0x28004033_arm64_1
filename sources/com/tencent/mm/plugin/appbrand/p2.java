package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f81267d;

    public p2(AppBrandRuntime appBrandRuntime) {
        this.f81267d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iL;
        nb1.d dVar;
        AppBrandRuntime appBrandRuntime = this.f81267d;
        nb1.g gVarK0 = appBrandRuntime.k0();
        if (gVarK0 == null) {
            return;
        }
        h21.r rVarP = appBrandRuntime.P();
        if (rVarP == null) {
            dVar = new nb1.d(appBrandRuntime.a0().f72849e, null, 0);
        } else {
            try {
                iL = zc1.z.l(rVarP.a().f258319d);
            } catch (Exception unused) {
                iL = -16777216;
            }
            dVar = new nb1.d(appBrandRuntime.a0().f72849e, null, iL);
        }
        gVarK0.setWindowDescription(dVar);
        wt0.d0.f417016a.m(new o2(this, gVarK0, dVar), appBrandRuntime.a0().f72850f, wt0.q0.f417042d);
    }
}
