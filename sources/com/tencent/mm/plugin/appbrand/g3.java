package com.tencent.mm.plugin.appbrand;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes8.dex */
public class g3 implements d3, c65.a {

    /* renamed from: d */
    public volatile boolean f73749d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandRuntime f73750e;

    public g3(AppBrandRuntime appBrandRuntime, m2 m2Var) {
        this.f73750e = appBrandRuntime;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime_$_RuntimePrepareAllDoneInitNotify", "<init> appId[%s] hash[%d]", appBrandRuntime.f70470m, Integer.valueOf(hashCode()));
        appBrandRuntime.keep(this);
        this.f73749d = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.d3
    public void a() {
        if (this.f73749d) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime_$_RuntimePrepareAllDoneInitNotify", "PrepareAllDoneInitNotify.done() hash[%d] check1 dead appId[%s]", Integer.valueOf(hashCode()), this.f73750e.f70470m);
            return;
        }
        this.f73750e.c("RuntimePrepareAllDoneInitNotify enqueue", new Object[0]);
        jc1.l.i(this.f73750e.f70472o.f72848d, "internal:prepare", "\u5c0f\u7a0b\u5e8f\u8d44\u6e90\u51c6\u5907\u5b8c\u6210");
        f3 f3Var = new f3(this);
        try {
            AppBrandRuntime appBrandRuntime = this.f73750e;
            appBrandRuntime.f70466g.dump(appBrandRuntime.f70467h, "AppBrandRuntimeProfile|dump mUiHandler");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime_$_RuntimePrepareAllDoneInitNotify", "dumpUiThreadInQueueMessages get exception:%s", th6);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "AppBrandRuntimeProfile|dump main thread stacktrace tid  " + Looper.getMainLooper().getThread().getId(), null);
        for (StackTraceElement stackTraceElement : Looper.getMainLooper().getThread().getStackTrace()) {
            ((AppBrandRuntime$$a) this.f73750e.f70467h).println("AppBrandRuntimeProfile|dump main thread stacktrace    " + stackTraceElement.toString());
        }
        xe xeVar = this.f73750e.f70466g;
        Handler handler = xeVar.f86887b;
        if (handler != null) {
            handler.postAtFrontOfQueue(f3Var);
        } else {
            xeVar.f86886a.postAtFrontOfQueue(f3Var);
        }
        this.f73750e.Z3(this);
    }

    @Override // c65.a
    public void dead() {
        this.f73749d = true;
    }
}
