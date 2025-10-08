package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.os.CancellationSignal;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.appcache.AssetReader;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction;
import com.tencent.mm.plugin.appbrand.launching.AppStartupPerformanceReportBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public class e7 implements com.tencent.mm.plugin.appbrand.launching.n1 {

    /* renamed from: d, reason: collision with root package name */
    public volatile CancellationSignal f73561d;

    /* renamed from: e, reason: collision with root package name */
    public volatile CancellationSignal f73562e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.launching.r1 f73563f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j8 f73564g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k6 f73565h;

    public e7(k6 k6Var, com.tencent.mm.plugin.appbrand.launching.r1 r1Var, j8 j8Var) {
        this.f73565h = k6Var;
        this.f73563f = r1Var;
        this.f73564g = j8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void A() {
        boolean z16 = this.f73565h.q0() || this.f73563f.f80219b;
        this.f73565h.c("onSyncJsApiInfoStart task[%d] interrupted[%b]", Integer.valueOf(this.f73563f.hashCode()), Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        try {
            com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f73565h.f70470m, true).M = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "onSyncJsApiInfoStart get QualitySession with appId[%s], e=%s", this.f73565h.f70470m, e16);
        }
        h3 h3Var = this.f73565h.f79161i2;
        if (h3Var != null) {
            h3Var.l(n4.SYNC_JSAPIINFO);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "AppBrandRuntimeBoostStrategy boost null!", null);
        }
    }

    public final CancellationSignal a(final Runnable runnable) {
        k6 k6Var = this.f73565h;
        if (k6Var.f70464e == null) {
            k6Var.e2();
            return null;
        }
        final Activity activityU = k6Var.U();
        if (activityU == null) {
            k6Var.e2();
            return null;
        }
        if (k6Var.X != null) {
            final CancellationSignal cancellationSignal = new CancellationSignal();
            k6Var.g1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.e7$$c
                @Override // java.lang.Runnable
                public final void run() {
                    final e7 e7Var = this.f73568d;
                    CancellationSignal cancellationSignal2 = cancellationSignal;
                    final Runnable runnable2 = runnable;
                    final Activity activity = activityU;
                    e7Var.getClass();
                    if (cancellationSignal2.isCanceled()) {
                        if (runnable2 instanceof de5.b) {
                            ((de5.b) runnable2).b();
                        }
                    } else {
                        final androidx.lifecycle.v vVar = new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.appbrand.e7$$e
                            @Override // androidx.lifecycle.v
                            public final void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m mVar) {
                                e7 e7Var2 = e7Var;
                                e7Var2.getClass();
                                int i16 = u7.f84056a[mVar.ordinal()];
                                if (i16 == 1) {
                                    e7Var2.f73565h.e2();
                                } else {
                                    if (i16 != 2) {
                                        return;
                                    }
                                    runnable2.run();
                                }
                            }
                        };
                        ((FragmentActivity) activity).getLifecycle().a(vVar);
                        final androidx.lifecycle.v vVar2 = new androidx.lifecycle.v() { // from class: com.tencent.mm.plugin.appbrand.e7$$f
                            @Override // androidx.lifecycle.v
                            public final void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m mVar) {
                                if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                                    ((FragmentActivity) activity).getLifecycle().c(vVar);
                                }
                            }
                        };
                        ((w2) e7Var.f73565h.N).f85682d.a(vVar2);
                        cancellationSignal2.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: com.tencent.mm.plugin.appbrand.e7$$g
                            @Override // android.os.CancellationSignal.OnCancelListener
                            public final void onCancel() {
                                e7 e7Var2 = e7Var;
                                Activity activity2 = activity;
                                androidx.lifecycle.x xVar = vVar;
                                androidx.lifecycle.v vVar3 = vVar2;
                                Runnable runnable3 = runnable2;
                                e7Var2.getClass();
                                ((FragmentActivity) activity2).getLifecycle().c(xVar);
                                e7Var2.f73565h.N.getLifecycle().c(vVar3);
                                if (runnable3 instanceof de5.b) {
                                    ((de5.b) runnable3).b();
                                }
                            }
                        });
                    }
                }
            });
            return cancellationSignal;
        }
        runnable.run();
        if (!(runnable instanceof de5.b)) {
            return null;
        }
        CancellationSignal cancellationSignal2 = new CancellationSignal();
        cancellationSignal2.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: com.tencent.mm.plugin.appbrand.e7$$d
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                ((de5.b) runnable).b();
            }
        });
        return cancellationSignal2;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void d() {
        boolean z16 = this.f73565h.q0() || this.f73563f.f80219b;
        this.f73565h.c("onSyncAppidABTestStart task[%d] interrupted[%b]", Integer.valueOf(this.f73563f.hashCode()), Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        try {
            com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f73565h.f70470m, true).N = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "onSyncAppidABTestStart get QualitySession with appId[%s], e=%s", this.f73565h.f70470m, e16);
        }
        h3 h3Var = this.f73565h.f79161i2;
        if (h3Var != null) {
            h3Var.l(n4.SYNC_APPID_ABTEST_INFO);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "AppBrandRuntimeBoostStrategy boost null!", null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void e(long j16) {
        boolean z16 = this.f73565h.q0() || this.f73563f.f80219b;
        this.f73565h.c("onDownloadStarted(%s) task[%d] interrupted[%b]", com.tencent.mm.sdk.platformtools.x8.v(j16), Integer.valueOf(this.f73563f.hashCode()), Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        k6 k6Var = this.f73565h;
        k6Var.f79156d2 = true;
        if (k6Var.f79155c2 != null) {
            this.f73565h.f79155c2.f82954b = true;
        }
        try {
            com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f73565h.f70470m, true).L = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "onSyncLaunchStart get QualitySession with appId[%s], e=%s", this.f73565h.f70470m, e16);
        }
        k6 k6Var2 = this.f73565h;
        boolean z17 = k6Var2.f79156d2;
        if (k6Var2.L1() && k6Var2.i2() != null) {
            com.tencent.mm.plugin.appbrand.game.preload.j.a().f73789h = z17;
        }
        h3 h3Var = this.f73565h.f79161i2;
        if (h3Var != null) {
            h3Var.l(n4.SYNC_GET_CODE);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void g(String str) {
        boolean z16 = this.f73565h.q0() || this.f73563f.f80219b;
        this.f73565h.c("notifyStartMigrateTargetApp, task[%d], interrupted[%b]", Integer.valueOf(this.f73563f.hashCode()), Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        this.f73565h.s2(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void p() {
        boolean z16 = this.f73565h.q0() || this.f73563f.f80219b;
        this.f73565h.c("onSyncLaunchStart task[%d] interrupted[%b]", Integer.valueOf(this.f73563f.hashCode()), Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        try {
            com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f73565h.f70470m, true).K = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "onSyncLaunchStart get QualitySession with appId[%s], e=%s", this.f73565h.f70470m, e16);
        }
        h3 h3Var = this.f73565h.f79161i2;
        if (h3Var != null) {
            h3Var.l(n4.SYNC_LAUNCH);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void q() {
        boolean z16 = this.f73565h.q0() || this.f73563f.f80219b;
        this.f73565h.c("notifyAppRestartOnLaunchRequestedLatestVersion, task[%d], interrupted[%b]", Integer.valueOf(this.f73563f.hashCode()), Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        this.f73562e = a(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.e7$$b
            @Override // java.lang.Runnable
            public final void run() {
                k6 k6Var = this.f73567d.f73565h;
                k91.b bVar = k91.b.f287800d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeRestartHelper", "restartAppImplOnLaunchRequestedLatestVersion appId:%s", k6Var.f70470m);
                new qe$$a(k6Var, bVar).run();
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.y4
    public void r(int i16) {
        this.f73565h.r(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void v() {
        boolean z16 = this.f73565h.q0() || this.f73563f.f80219b;
        boolean z17 = this.f73565h.a0().f72873l2;
        this.f73565h.c("onLaunchTimeoutFallbackReloadRequested, task[%d], interrupted[%b], isBackupWxaAttrsAlreadyUsed[%b]", Integer.valueOf(this.f73563f.hashCode()), Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (z16 || z17) {
            return;
        }
        this.f73561d = a(new i7(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void w(AppBrandSysConfigLU appBrandSysConfigLU, AppBrandLaunchErrorAction appBrandLaunchErrorAction, final AppStartupPerformanceReportBundle appStartupPerformanceReportBundle) {
        final AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) appBrandSysConfigLU;
        boolean z16 = this.f73563f.f80219b;
        boolean z17 = this.f73565h.R;
        boolean zQ0 = this.f73565h.q0();
        boolean z18 = this.f73561d != null;
        jc1.l.e(this.f73565h.f70470m, "internal:prepare", "AppBrandPrepareTask.onPrepareDone");
        k6 k6Var = this.f73565h;
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(this.f73563f.hashCode());
        objArr[1] = Boolean.valueOf(appBrandSysConfigWC == null);
        objArr[2] = Boolean.valueOf(z16);
        objArr[3] = Boolean.valueOf(z17);
        objArr[4] = Boolean.valueOf(zQ0);
        objArr[5] = Boolean.valueOf(z18);
        k6Var.c("AppBrandPrepareTask.onPrepareDone task[%d] null==config?[%b], isInterruptedBeforePrepareDone[%b], runtimeFinishing[%b %b], isFallbackReloadRequested[%b]", objArr);
        if (z16 || z17 || zQ0) {
            this.f73565h.G.a("destroyed");
            return;
        }
        if (appBrandSysConfigWC == null) {
            com.tencent.mm.plugin.appbrand.keylogger.w.b(this.f73565h.f70470m, KSProcessWeAppLaunch.stepPrepareResourceWaitForResult);
            com.tencent.mm.plugin.appbrand.keylogger.w.b(this.f73565h.f70470m, KSProcessWeAppLaunch.stepColdLaunchFailed);
            com.tencent.mm.plugin.appbrand.keylogger.w.i(KSProcessWeAppLaunch.class, this.f73565h.f70470m);
            this.f73565h.G.a(StateEvent.ProcessResult.FAILED);
            if (this.f73561d != null) {
                return;
            }
            this.f73565h.f2(new f7(this, appBrandLaunchErrorAction));
            if (appBrandLaunchErrorAction != null) {
                com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.d(this.f73565h, com.tencent.mm.plugin.appbrand.jsapi.fakenative.h0.LaunchFailed);
            }
            String str = this.f73565h.f70470m;
            String strX = this.f73565h.X();
            AppBrandStatObject appBrandStatObjectH1 = this.f73565h.H1();
            if (appBrandStatObjectH1 == null || com.tencent.mm.sdk.platformtools.x8.K0(appBrandStatObjectH1.f82717m)) {
                return;
            }
            com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.k0.b(4, str, strX, appBrandStatObjectH1.f82717m, 0L);
            return;
        }
        this.f73565h.c("AppBrandPrepareTask.onPrepareDone task[%d] pkg[%s]", Integer.valueOf(this.f73563f.hashCode()), appBrandSysConfigWC.f258277r);
        if (this.f73561d != null) {
            this.f73561d.cancel();
            this.f73561d = null;
        }
        if (this.f73562e != null) {
            this.f73562e.cancel();
            this.f73562e = null;
        }
        com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f73565h.f70470m, KSProcessWeAppLaunch.stepPrepareResourceWaitForResult);
        com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f73565h.f70470m, KSProcessWeAppLaunch.stepPrepareResourceGroup);
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f73565h.f70470m, KSProcessWeAppLaunch.stepSetupConfigsPostResourcePrepared);
        ICommLibReader iCommLibReaderL2 = this.f73565h.l2(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onPrepareDone runtimeLibReader[%s] of runtime[%s], relyCommLibUpdate[%b], updatedCommLibVersionInLaunch[%d]", iCommLibReaderL2, this.f73565h.toString(), Boolean.valueOf(appBrandSysConfigWC.A.f28836g), Integer.valueOf(appBrandSysConfigWC.A.f28840n));
        if (iCommLibReaderL2 == null) {
            this.f73565h.G.a("FATAL");
            return;
        }
        if (com.tencent.mm.plugin.appbrand.appcache.h7.f71176d && (iCommLibReaderL2 instanceof AssetReader) && appBrandSysConfigWC.A.f28840n > 0) {
            this.f73565h.G.a("reload");
            com.tencent.mm.sdk.platformtools.x3.h(new g7(this));
            return;
        }
        this.f73565h.d(iCommLibReaderL2);
        this.f73565h.G.c();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f73565h.f70472o.f72851g) && this.f73565h.a0().L != appBrandSysConfigWC.f258277r.pkgVersion) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "onPrepareDone, InitConfig.appVersion(%d) != SysConfig.appVersion(%d), appId:%s", Integer.valueOf(this.f73565h.a0().L), Integer.valueOf(appBrandSysConfigWC.f258277r.pkgVersion), this.f73565h.f70470m);
            if (this.f73565h.f70497z1) {
                nh5.a.h("InitConfig.appVersion != SysConfig.appVersion @smoothieli");
                throw null;
            }
        }
        ((m2) this.f73565h.D).add(appBrandSysConfigWC);
        ((m2) this.f73565h.D).add(appStartupPerformanceReportBundle);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final h3 h3Var = this.f73565h.f79161i2;
        if (h3Var != null) {
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.h3$$d
                @Override // java.lang.Runnable
                public final void run() {
                    h3 h3Var2 = h3Var;
                    e65.q qVar = h3Var2.f73829n;
                    if (qVar == null) {
                        h3Var2.j();
                        return;
                    }
                    f65.j jVar = f65.d.f226143b;
                    ((e65.q) qVar.a(jVar, new y3(h3Var2))).q(jVar, new x3(h3Var2));
                }
            };
            synchronized (h3Var.f73827l) {
                if (h3Var.f73826k.get()) {
                    runnable.run();
                } else {
                    h3Var.f73827l.addLast(runnable);
                }
            }
        }
        String str2 = this.f73565h.f70470m;
        List list = (List) ((HashMap) fc1.b.f227708a.f227709a).get(KSProcessWeAppLaunch.NAME);
        if (list != null && list.size() > 0) {
            s.e.a(list.get(0));
            throw null;
        }
        if (this.f73565h.f79163k2 != null) {
            this.f73565h.f79163k2.b();
        }
        ((m2) this.f73565h.D).add(appBrandSysConfigWC.A.f28833d);
        ((m2) this.f73565h.D).add(new ib1.n(appBrandSysConfigWC.B));
        ((m2) this.f73565h.D).add(new jb1.b(appBrandSysConfigWC.C));
        k6 k6Var2 = this.f73565h;
        k6Var2.getClass();
        k6Var2.O1 = new ib1.a1(k6Var2);
        try {
            String str3 = String.format(Locale.ENGLISH, "AppBrandRuntimeWC(%s)#resetAppConfig", this.f73565h.f70470m);
            final k6 k6Var3 = this.f73565h;
            je.g.b(str3, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.e7$$a
                @Override // java.lang.Runnable
                public final void run() {
                    k6Var3.R1();
                }
            });
            h3 h3Var2 = this.f73565h.f79161i2;
            if (h3Var2 != null) {
                k6 k6Var4 = h3Var2.f73817b;
                if (!k6Var4.L1() && ((k6Var4.D1() != 1030 || !DebuggerShell.f73159d) && ne.d1.b(k6Var4, k6Var4.X(), false))) {
                    e65.q qVar = h3Var2.f73829n;
                    if (qVar != null) {
                        qVar.B();
                    }
                    h3Var2.j();
                }
            }
            final x5 x5Var = (x5) this.f73564g.f74059b;
            final String str4 = x5Var.f86872b.f70470m;
            ((rd5.t0) rd5.t0.f344539d).a(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.x5$$a
                @Override // java.lang.Runnable
                public final void run() {
                    x5 x5Var2 = x5Var;
                    AppStartupPerformanceReportBundle appStartupPerformanceReportBundle2 = appStartupPerformanceReportBundle;
                    AppBrandSysConfigWC appBrandSysConfigWC2 = appBrandSysConfigWC;
                    long j16 = jCurrentTimeMillis;
                    String str5 = str4;
                    x5Var2.getClass();
                    try {
                        QualitySessionRuntime qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(x5Var2.f86872b);
                        if (qualitySessionRuntimeA != null) {
                            com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.m(x5Var2.f86872b, qualitySessionRuntimeA, appStartupPerformanceReportBundle2);
                            if (appBrandSysConfigWC2 != null) {
                                try {
                                    com.tencent.mm.plugin.appbrand.report.quality.c.c(appBrandSysConfigWC2, qualitySessionRuntimeA, appStartupPerformanceReportBundle2, x5Var2.f86872b, j16);
                                    int i16 = appBrandSysConfigWC2.Y.I * 1000;
                                    com.tencent.mm.plugin.appbrand.report.quality.u uVar = com.tencent.mm.plugin.appbrand.report.quality.r0.f83217l;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QualitySampleHelper", "updateSampleInterval :%d", Integer.valueOf(i16));
                                    com.tencent.mm.plugin.appbrand.report.quality.i1.f83120a.f83149a = i16;
                                } catch (Throwable th6) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimePrepareProcessResultReporterBlockingProcess", "onPrepareDone [%s] reportResourceReady e = %s", str5, th6);
                                }
                            }
                        }
                    } finally {
                        x5Var2.d();
                    }
                }
            });
            com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f73565h.f70470m, KSProcessWeAppLaunch.stepSetupConfigsPostResourcePrepared);
            this.f73565h.getClass();
            com.tencent.mm.plugin.appbrand.keepalive.j jVar = com.tencent.mm.plugin.appbrand.keepalive.j.INSTANCE;
            k6 k6Var5 = this.f73565h;
            jVar.getClass();
            k6Var5.M.a(new com.tencent.mm.plugin.appbrand.keepalive.f(jVar, k6Var5));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKeepAliveManager", "setUp process:%s", com.tencent.mm.app.z.f51272c);
            this.f73565h.f79155c2 = null;
            this.f73565h.g1(new h7(this));
            if (this.f73565h.f79164l2 != null) {
                if (this.f73563f.f80219b || !ym5.a.a(appBrandSysConfigWC.N, 2)) {
                    this.f73565h.f79164l2.a();
                } else {
                    this.f73565h.f79164l2.b();
                }
            }
            if (!this.f73563f.f80219b) {
                com.tencent.mm.plugin.appbrand.launching.j2 j2Var = new com.tencent.mm.plugin.appbrand.launching.j2(this.f73565h, this.f73564g);
                LinkedList linkedList = j2Var.f79821c;
                if (linkedList.size() <= 0) {
                    j2Var.f79820b.d();
                } else {
                    je.c cVar = new je.c(new com.tencent.mm.plugin.appbrand.launching.i2(j2Var), linkedList.size());
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((di5.l) it.next()).invoke(new com.tencent.mm.plugin.appbrand.launching.h2(cVar));
                    }
                }
            }
            g11.b0 b0Var = this.f73565h.f79168p2;
            if (b0Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSplashAdLogic[AppBrandSplashAd]", "onResourceReadyReceived", null);
                b0Var.f234999l = true;
                b0Var.b();
            }
            this.f73565h.c("onPrepareDone stuffs task[%d] cost[%dms] interrupted[%b]", Integer.valueOf(this.f73563f.hashCode()), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Boolean.valueOf(this.f73563f.f80219b));
            jc1.l.g(this.f73565h.f70470m);
        } catch (com.tencent.mm.plugin.appbrand.appstorage.q1 unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "onPrepareDone [%s] commLib not ready", this.f73565h.f70470m);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.n1
    public void x(final int i16) {
        boolean z16 = this.f73565h.q0() || this.f73563f.f80219b;
        this.f73565h.c("onDownloadProgress(%d), task[%d] hasDownload[%b]", Integer.valueOf(i16), Integer.valueOf(this.f73563f.hashCode()), Boolean.valueOf(this.f73565h.f79156d2));
        if (z16) {
            return;
        }
        final k6 k6Var = this.f73565h;
        k6Var.getClass();
        k6Var.g1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntime$$f
            @Override // java.lang.Runnable
            public final void run() {
                com.tencent.mm.plugin.appbrand.ui.tc tcVar = k6Var.f70480s;
                if (tcVar != null) {
                    tcVar.setProgress(i16);
                }
            }
        });
        k6Var.G.getClass();
    }
}
