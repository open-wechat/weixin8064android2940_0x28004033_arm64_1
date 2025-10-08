package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f73618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f73619e;

    public f3(g3 g3Var) {
        this.f73619e = g3Var;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f73618d = SystemClock.elapsedRealtime();
    }

    @Override // java.lang.Runnable
    public void run() {
        jc1.l.h(this.f73619e.f73750e.f70472o.f72848d, this.f73619e.f73750e.A1);
        jc1.l.h(this.f73619e.f73750e.f70472o.f72848d, this.f73619e.f73750e.f70472o.f72860s);
        if (this.f73619e.f73749d) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime_$_RuntimePrepareAllDoneInitNotify", "PrepareAllDoneInitNotify.done() hash[%d] check2 dead appId[%s]", Integer.valueOf(hashCode()), this.f73619e.f73750e.f70470m);
            return;
        }
        AppBrandRuntime appBrandRuntime = this.f73619e.f73750e;
        appBrandRuntime.C1 = null;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        appBrandRuntime.c("RuntimePrepareAllDoneInitNotify run() waited %dms", Long.valueOf(SystemClock.elapsedRealtime() - this.f73618d));
        g3 g3Var = this.f73619e;
        g3Var.getClass();
        try {
            AppBrandRuntime appBrandRuntime2 = g3Var.f73750e;
            appBrandRuntime2.f70466g.dump(appBrandRuntime2.f70467h, "AppBrandRuntimeProfile|dump mUiHandler");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime_$_RuntimePrepareAllDoneInitNotify", "dumpUiThreadInQueueMessages get exception:%s", th6);
        }
        AppBrandRuntime appBrandRuntime3 = this.f73619e.f73750e;
        jc1.l.i(appBrandRuntime3.f70472o.f72848d, "internal:prepare", "AppBrandRuntime#initRuntime");
        if (!appBrandRuntime3.q0()) {
            if (appBrandRuntime3.o0()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime", "initRuntime, mInitialized TRUE !!!  go check callee %s", com.tencent.mm.sdk.platformtools.c4.c(new Throwable()));
            } else {
                appBrandRuntime3.c("initRuntime", new Object[0]);
                new b2(appBrandRuntime3).run();
            }
        }
        jc1.l.g(this.f73619e.f73750e.f70470m);
    }
}
