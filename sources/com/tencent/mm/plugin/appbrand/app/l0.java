package com.tencent.mm.plugin.appbrand.app;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.util.Pair;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShellClientProcessHelper$receiver$1;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandProcessSuicideNotifyTask$Args;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;
import com.tencent.xweb.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class l0 extends zc1.a {

    /* renamed from: h */
    public static final AtomicBoolean f70817h = new AtomicBoolean(false);

    /* renamed from: i */
    public static final l0 f70818i = new l0();

    /* renamed from: d */
    public final AtomicInteger f70819d = new AtomicInteger(0);

    /* renamed from: e */
    public final AtomicBoolean f70820e = new AtomicBoolean();

    /* renamed from: f */
    public final Set f70821f = new HashSet();

    /* renamed from: g */
    public boolean f70822g = false;

    public static void b(AppBrandUI appBrandUI, String str) {
        AppBrandProcessSuicideLogic$RebootProcessAndTask appBrandProcessSuicideLogic$RebootProcessAndTask = new AppBrandProcessSuicideLogic$RebootProcessAndTask();
        appBrandProcessSuicideLogic$RebootProcessAndTask.f70647f = com.tencent.mm.app.z.f51272c;
        Pair pairV7 = appBrandUI.v7(appBrandUI.getIntent());
        appBrandProcessSuicideLogic$RebootProcessAndTask.f70648g = (AppBrandInitConfigWC) pairV7.first;
        appBrandProcessSuicideLogic$RebootProcessAndTask.f70649h = (AppBrandStatObject) pairV7.second;
        appBrandProcessSuicideLogic$RebootProcessAndTask.f70650i = str;
        appBrandProcessSuicideLogic$RebootProcessAndTask.e();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/app/AppBrandProcessSuicideLogic", "rebootProcessAndTask", "(Lcom/tencent/mm/plugin/appbrand/ui/AppBrandUI;Ljava/lang/String;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/appbrand/app/AppBrandProcessSuicideLogic", "rebootProcessAndTask", "(Lcom/tencent/mm/plugin/appbrand/ui/AppBrandUI;Ljava/lang/String;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        int iMyPid = Process.myPid();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iMyPid));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/app/AppBrandProcessSuicideLogic", "rebootProcessAndTask", "(Lcom/tencent/mm/plugin/appbrand/ui/AppBrandUI;Ljava/lang/String;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/plugin/appbrand/app/AppBrandProcessSuicideLogic", "rebootProcessAndTask", "(Lcom/tencent/mm/plugin/appbrand/ui/AppBrandUI;Ljava/lang/String;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }

    public static void c(final p0 p0Var) {
        Iterator it = ((HashSet) f70818i.f70821f).iterator();
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            if (activity instanceof AppBrandUI) {
                activity.finish();
            }
        }
        ((rd5.t0) rd5.t0.f344539d).b(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.app.l0$$c
            @Override // java.lang.Runnable
            public final void run() {
                l0.f70818i.a(null, p0Var);
            }
        }, "MicroMsg.AppBrandProcessSuicideLogic");
    }

    public final void a(Class cls, p0 reason) {
        int iA0 = com.tencent.mm.sdk.platformtools.x8.a0(((vg0.c) rg0.j1.p().a()).f381490c);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandReporterManager", "report now process mem : %d", Integer.valueOf(iA0));
        int i16 = iA0 <= 90 ? 2 : iA0 <= 130 ? 3 : iA0 <= 170 ? 4 : iA0 <= 210 ? 5 : 6;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(386L, 1L, 1L, false);
        g0Var.idkeyStat(386L, i16, 1L, false);
        try {
            KVCommCrossProcessReceiver.d();
            com.tencent.mm.plugin.appbrand.report.d.f(true);
            com.tencent.mm.plugin.appbrand.report.g0.f82772a.c("cleanupAndSuicideInWorker", false);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandProcessSuicideLogic", e16, "sendKV", new Object[0]);
        }
        if (DebuggerShell.f73159d && DebuggerShell.f73158c) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandProcessSuicideLogic", "cleanupAndSuicideInWorker, lastActivity:%s, reason:%s, skip for main process.", cls, reason);
            return;
        }
        if (com.tencent.mm.app.z.f51272c.endsWith("appbrand1") && com.tencent.mm.plugin.magicbrush.p4.f139358b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandProcessSuicideLogic", "cleanupAndSuicideInWorker, but mb2.0 is running, lastActivity:%s, reason: %s", cls, reason);
            this.f70822g = true;
            return;
        }
        if (p0.MB_2_0_RUNTIME_DESTROYED == reason) {
            if (!AppExplicitBackgroundOwner.INSTANCE.isBackground() && !AppDeepBackgroundOwner.INSTANCE.isBackground() && !this.f70822g) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandProcessSuicideLogic", "cleanupAndSuicideInWorker, mb2.0 is no longer alive, but no other attempts produced before, skip for %s", reason);
                return;
            }
            this.f70822g = false;
        }
        boolean z16 = !com.tencent.mm.plugin.appbrand.v1.f85385a.isEmpty();
        if (a.f70654a == null || a.f70655b == null) {
            try {
                b.a((Application) com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext());
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandProcessSuicideLogic.ActivityThreadHackDetector", "hack ActivityThread failed %s", th6);
            }
        }
        Handler handler = a.f70655b;
        boolean z17 = handler != null && (handler.hasMessages(100) || handler.hasMessages(126) || ((Build.VERSION.SDK_INT == 28 && handler.hasMessages(160)) || handler.hasMessages(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX)));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSuicideLogic", "before suicide, dump DataCenter %s", nt0.k2.d().toString());
        Object[] objArr = new Object[1];
        objArr[0] = cls == null ? "null" : cls.getName();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSuicideLogic", "before suicide, last activity is %s", objArr);
        AtomicBoolean atomicBoolean = this.f70820e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSuicideLogic", "before suicide, mActivityRecreatingByConfigurationChanged %B", Boolean.valueOf(atomicBoolean.get()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSuicideLogic", "before suicide, hasPersistentRuntimes %B", Boolean.valueOf(z16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSuicideLogic", "before suicide, hasPendingLaunchActivity %B", Boolean.valueOf(z17));
        AtomicInteger atomicInteger = this.f70819d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSuicideLogic", "before suicide, activity count %d", Integer.valueOf(atomicInteger.get()));
        com.tencent.mm.sdk.platformtools.m2.c();
        if (WebView.f204181q) {
            com.tencent.xweb.d.g().flush();
        }
        if (atomicBoolean.get() || z16 || z17 || atomicInteger.get() > 0) {
            return;
        }
        if (com.tencent.mm.ipcinvoker.d0.g(com.tencent.mm.sdk.platformtools.z9.f182649a) && com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.a.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandProcessSuicideLogic", "ble isKeepingAlive, skip suicide", null);
            return;
        }
        DebuggerShellClientProcessHelper$receiver$1 debuggerShellClientProcessHelper$receiver$1 = com.tencent.mm.plugin.appbrand.debugger.f.f73315a;
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(com.tencent.mm.plugin.appbrand.debugger.f.f73315a);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.DebuggerShellClientProcessHelper", "unregisterReceiver get exception " + th7, null);
        }
        kotlin.jvm.internal.o.g(reason, "reason");
        if (com.tencent.mm.sdk.platformtools.a3.p()) {
            String str = com.tencent.mm.app.z.f51272c;
            kotlin.jvm.internal.o.f(str, "getProcessName(...)");
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            df0.a.b(new AppBrandProcessSuicideNotifyTask$Args(str, System.currentTimeMillis(), reason.f70878d), new hc1.o(), null);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/app/AppBrandProcessSuicideLogic", "cleanupAndSuicideInWorker", "(Ljava/lang/Class;Lcom/tencent/mm/plugin/appbrand/app/AppBrandProcessSuicideLogic$SUICIDE_REASON;)V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/appbrand/app/AppBrandProcessSuicideLogic", "cleanupAndSuicideInWorker", "(Ljava/lang/Class;Lcom/tencent/mm/plugin/appbrand/app/AppBrandProcessSuicideLogic$SUICIDE_REASON;)V", "java/lang/System_EXEC_", "exit", "(I)V");
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f70820e.set(false);
        if (((HashSet) this.f70821f).add(activity)) {
            this.f70819d.incrementAndGet();
        }
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if ((((HashSet) this.f70821f).remove(activity) ? this.f70819d.decrementAndGet() : this.f70819d.get()) == 0) {
            ((rd5.t0) rd5.t0.f344539d).b(new m0(this, activity.getClass()), "MicroMsg.AppBrandProcessSuicideLogic");
        }
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if ((activity instanceof AppBrandUI) && activity.isFinishing()) {
            com.tencent.mm.plugin.appbrand.report.g0.f82772a.c("onActivityStopped", false);
        }
    }
}
