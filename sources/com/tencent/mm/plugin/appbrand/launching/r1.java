package com.tencent.mm.plugin.appbrand.launching;

import android.app.Activity;
import android.os.Process;
import com.tencent.mm.plugin.appbrand.appcache.AssetReader;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class r1 {

    /* renamed from: a */
    public final AppBrandPrepareTask$PrepareParams f80218a;

    /* renamed from: b */
    public volatile transient boolean f80219b = false;

    /* renamed from: c */
    public volatile transient q8 f80220c;

    /* renamed from: d */
    public volatile transient com.tencent.mm.ipcinvoker.r f80221d;

    /* renamed from: e */
    public volatile transient WeakReference f80222e;

    public r1(Activity activity, com.tencent.mm.plugin.appbrand.k6 k6Var) {
        this.f80222e = new WeakReference(activity);
        AppBrandPrepareTask$PrepareParams appBrandPrepareTask$PrepareParams = new AppBrandPrepareTask$PrepareParams();
        this.f80218a = appBrandPrepareTask$PrepareParams;
        appBrandPrepareTask$PrepareParams.f79507d = com.tencent.mm.app.z.f51272c;
        appBrandPrepareTask$PrepareParams.f79509f = k6Var.a0();
        appBrandPrepareTask$PrepareParams.f79510g = k6Var.H1();
        appBrandPrepareTask$PrepareParams.f79511h = k6Var.l2(false);
        appBrandPrepareTask$PrepareParams.f79508e = k6Var.a0().K1;
    }

    public static void a(r1 r1Var, AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult) {
        r1Var.getClass();
        o1 o1Var = appBrandPrepareTask$PrepareResult.f79512d;
        AppBrandInitConfigWC appBrandInitConfigWC = r1Var.f80218a.f79509f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "[applaunch] runInClientProcess, event = %s, %s %d", o1Var, appBrandInitConfigWC.f72848d, Integer.valueOf(appBrandInitConfigWC.f72851g));
        if (o1Var == null) {
            return;
        }
        switch (o1Var) {
            case EVENT_NEED_DOWNLOAD:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.e(appBrandPrepareTask$PrepareResult.f79517i);
                    break;
                }
                break;
            case EVENT_PREPARE_DONE:
                AppBrandSysConfigWC appBrandSysConfigWC = appBrandPrepareTask$PrepareResult.f79514f;
                if (appBrandSysConfigWC == null && appBrandPrepareTask$PrepareResult.f79513e == null) {
                    ((rd5.t0) rd5.t0.f344539d).g(new f1(r1Var));
                } else if (appBrandSysConfigWC != null) {
                    ((rd5.t0) rd5.t0.f344539d).g(new g1(r1Var));
                }
                if (r1Var.f80220c == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPrepareTask", "runInClientProcess, prepare done, but callback is null", null);
                    break;
                } else {
                    AppBrandSysConfigWC appBrandSysConfigWC2 = appBrandPrepareTask$PrepareResult.f79514f;
                    if (appBrandSysConfigWC2 != null) {
                        ((rd5.t0) rd5.t0.f344539d).a(new h1(r1Var, appBrandSysConfigWC2.f258277r));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "runInClientProcess, config null", null);
                    }
                    try {
                        r1Var.f80220c.w(appBrandPrepareTask$PrepareResult.f79514f, appBrandPrepareTask$PrepareResult.f79513e, appBrandPrepareTask$PrepareResult.f79515g);
                        break;
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandPrepareTask", th6, "runInClientProcess, prepare done exception interrupted[%b] appId[%s]", Boolean.valueOf(r1Var.f80219b), r1Var.f80218a.f79509f.f72848d);
                        if (r1Var.f80219b) {
                            return;
                        }
                        Activity activity = (Activity) r1Var.f80222e.get();
                        if (activity != null) {
                            activity.finish();
                        }
                        com.tencent.mm.sdk.platformtools.x3.h(new i1(r1Var, th6));
                        return;
                    }
                }
                break;
            case EVENT_KILL_CLIENT_PROCESS:
                WeakReference weakReference = r1Var.f80222e;
                Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
                if (activity2 != null) {
                    activity2.finish();
                    activity2.overridePendingTransition(0, 0);
                }
                int iMyPid = Process.myPid();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iMyPid));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/launching/AppBrandPrepareTask", "onEventResult", "(Lcom/tencent/mm/plugin/appbrand/launching/AppBrandPrepareTask$PrepareResult;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/mm/plugin/appbrand/launching/AppBrandPrepareTask", "onEventResult", "(Lcom/tencent/mm/plugin/appbrand/launching/AppBrandPrepareTask$PrepareResult;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                break;
            case EVENT_DOWNLOAD_PROGRESS:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.x(appBrandPrepareTask$PrepareResult.f79516h);
                    break;
                }
                break;
            case EVENT_ON_SYNC_LAUNCH_START:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.p();
                    break;
                }
                break;
            case EVENT_DATA_TRANSFER_STATS:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.r(appBrandPrepareTask$PrepareResult.f79518m);
                    break;
                }
                break;
            case EVENT_ON_SYNC_JSAPIINFO_START:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.A();
                    break;
                }
                break;
            case EVENT_ON_LAUNCH_TIMEOUT_FALLBACK_BACKUP_WXAATTRS_RELOAD_REQUESTED:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.v();
                    break;
                }
                break;
            case EVENT_ON_SYNC_APPID_ABTEST_INFO_START:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.d();
                    break;
                }
                break;
            case EVENT_NOTIFY_APP_RESTART_ON_LAUNCH_REQUESTED:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.q();
                    break;
                }
                break;
            case EVENT_NOTIFY_START_MIGRATE_TARGET_APP:
                if (r1Var.f80220c != null) {
                    r1Var.f80220c.g(appBrandPrepareTask$PrepareResult.f79519n);
                    break;
                }
                break;
        }
    }

    public void b() {
        Object[] objArr = new Object[2];
        AppBrandPrepareTask$PrepareParams appBrandPrepareTask$PrepareParams = this.f80218a;
        objArr[0] = appBrandPrepareTask$PrepareParams == null ? null : appBrandPrepareTask$PrepareParams.f79509f.f72848d;
        objArr[1] = Integer.valueOf(appBrandPrepareTask$PrepareParams == null ? -1 : appBrandPrepareTask$PrepareParams.f79509f.f72851g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "interrupt() appId[%s] type[%d]", objArr);
        this.f80219b = true;
        q8 q8Var = this.f80220c;
        if (q8Var != null) {
            q8Var.dead();
        }
        if (this.f80221d != null) {
            com.tencent.mm.ipcinvoker.extension.l.c(this.f80221d);
            this.f80221d = null;
        }
    }

    public void c() {
        AppBrandPrepareTask$PrepareParams appBrandPrepareTask$PrepareParams = this.f80218a;
        ICommLibReader iCommLibReader = appBrandPrepareTask$PrepareParams.f79511h;
        String str = appBrandPrepareTask$PrepareParams.f79509f.f72848d;
        Locale locale = Locale.ENGLISH;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(iCommLibReader instanceof AssetReader);
        objArr[1] = Integer.valueOf(iCommLibReader == null ? -1 : iCommLibReader.i());
        objArr[2] = iCommLibReader == null ? "" : iCommLibReader.Z0();
        com.tencent.mm.plugin.appbrand.keylogger.w.a(KSProcessWeAppLaunch.class, str, String.format(locale, "CommLibInfo: useLocal=%b,libVersionInt=%d,libVersionStr=%s", objArr));
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, appBrandPrepareTask$PrepareParams, m1.class, new d1(this));
        AppBrandInitConfigWC appBrandInitConfigWC = appBrandPrepareTask$PrepareParams.f79509f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "[applaunch] startPrepare in appbrand %s, %d", appBrandInitConfigWC.f72848d, Integer.valueOf(appBrandInitConfigWC.f72851g));
    }
}
