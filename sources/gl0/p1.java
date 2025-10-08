package gl0;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.util.Pair;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.service.ProcessService$MMProcessService;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import fl0.k4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class p1 {

    /* renamed from: d */
    public static final h1 f254161d = new h1(null);

    /* renamed from: e */
    public static final oh5.g f254162e = oh5.h.b(oh5.i.f319903d, g1.f254099d);

    /* renamed from: a */
    public final oh5.g f254163a = oh5.h.a(j1.f254111d);

    /* renamed from: b */
    public final oh5.g f254164b = oh5.h.b(oh5.i.f319903d, l1.f254131d);

    /* renamed from: c */
    public boolean f254165c = true;

    public p1(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String procName) throws InterruptedException {
        kotlin.jvm.internal.o.g(procName, "procName");
        if (!kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, procName)) {
            com.tencent.mm.ipcinvoker.p pVar = (com.tencent.mm.ipcinvoker.p) ((ConcurrentHashMap) com.tencent.mm.ipcinvoker.q.b().f64390c).get(procName);
            if (pVar != null && pVar.f64383c) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Manager", "wait for connecting", null);
                try {
                    Thread.sleep(10000L);
                } catch (InterruptedException unused) {
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Manager", "ipc disconnect, proc=" + procName + ", from=" + com.tencent.mm.app.z.f51272c, null);
        com.tencent.mm.ipcinvoker.q qVarB = com.tencent.mm.ipcinvoker.q.b();
        qVarB.getClass();
        if (!((com.tencent.mm.ipcinvoker.y.b(procName) || ((ConcurrentHashMap) qVarB.f64390c).get(procName) == null) ? false : true)) {
            com.tencent.mm.ipcinvoker.q.b().c(procName);
        }
        synchronized (gu4.q.f256207d) {
            com.tencent.mm.sdk.platformtools.m2.s("MicoMsg.proc.ServiceConnection", "detach all service conn to proc: ".concat(procName), null);
            List list = (List) ((HashMap) gu4.q.f256208e.getValue()).get(procName);
            if (list != null) {
                ph5.h0.A(list, gu4.n.f256205d);
            }
        }
        if (kotlin.jvm.internal.o.b(z9.f182649a, procName)) {
            oq4.l.D(new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) NotifyReceiver.NotifyService.class));
            oq4.l.D(new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) ProcessService$MMProcessService.class));
        }
        Map map = yh.a.f436649a;
        com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.AmsInvokeListener", "#unbindProcess, proc=".concat(procName), null);
        Map map2 = yh.a.f436649a;
        synchronized (map2) {
            List<Pair> list2 = (List) ((LinkedHashMap) map2).get(procName);
            if (list2 != null && !list2.isEmpty()) {
                synchronized (list2) {
                    try {
                        for (Pair pair : list2) {
                            ServiceConnection serviceConnection = (ServiceConnection) ((WeakReference) pair.second).get();
                            com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.AmsInvokeListener", "unbind service conn: " + ((String) pair.first) + "@" + serviceConnection + ", proc=" + procName, null);
                            if (serviceConnection != null) {
                                try {
                                    com.tencent.mm.sdk.platformtools.a3.f181960a.unbindService(serviceConnection);
                                } catch (Throwable th6) {
                                    com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.AmsInvokeListener", "unbindService failed: " + th6.getMessage(), null);
                                }
                            }
                            try {
                                com.tencent.mm.sdk.platformtools.a3.f181960a.stopService(new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, Class.forName((String) pair.first)));
                            } catch (Throwable th7) {
                                com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.AmsInvokeListener", "stopService failed: " + th7.getMessage(), null);
                            }
                        }
                        list2.clear();
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.AmsInvokeListener", "modify err: " + e16.getMessage(), null);
                    }
                }
            }
        }
    }

    public final ApplicationExitInfo b(String procName, int i16) {
        kotlin.jvm.internal.o.g(procName, "procName");
        try {
            Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager activityManager = (ActivityManager) systemService;
            if (Build.VERSION.SDK_INT < 30) {
                return null;
            }
            List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(com.tencent.mm.sdk.platformtools.a3.f181961b, i16, 0);
            kotlin.jvm.internal.o.f(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
            for (ApplicationExitInfo applicationExitInfo : historicalProcessExitReasons) {
                if (kotlin.jvm.internal.o.b(applicationExitInfo.getProcessName(), procName)) {
                    return applicationExitInfo;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final List c() {
        try {
            Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager activityManager = (ActivityManager) systemService;
            if (Build.VERSION.SDK_INT >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(com.tencent.mm.sdk.platformtools.a3.f181961b, 0, 0);
                kotlin.jvm.internal.o.f(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                return historicalProcessExitReasons;
            }
        } catch (Exception unused) {
        }
        return ph5.p0.f327427d;
    }

    public final List d(String procName) {
        kotlin.jvm.internal.o.g(procName, "procName");
        if (Build.VERSION.SDK_INT >= 30) {
            List listC = c();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                if (kotlin.jvm.internal.o.b(((ApplicationExitInfo) obj).getProcessName(), procName)) {
                    arrayList.add(obj);
                }
            }
            return ph5.n0.Q0(arrayList);
        }
        List listC2 = c();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listC2) {
            ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj2;
            if (Build.VERSION.SDK_INT < 30) {
                throw new IllegalStateException("Stub!");
            }
            if (kotlin.jvm.internal.o.b(applicationExitInfo.getProcessName(), procName)) {
                arrayList2.add(obj2);
            }
        }
        return ph5.n0.Q0(arrayList2);
    }

    public final int e(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Object systemService = context.getSystemService("usagestats");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
            UsageStatsManager usageStatsManager = (UsageStatsManager) systemService;
            if (Build.VERSION.SDK_INT >= 28) {
                return usageStatsManager.getAppStandbyBucket();
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public final List f() {
        return (List) ((oh5.n) this.f254163a).getValue();
    }

    public final List g(Context context) {
        ph5.p0 p0Var = ph5.p0.f327427d;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Object systemService = context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            return runningAppProcesses == null ? p0Var : runningAppProcesses;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "getRunningTasks err: " + e16.getMessage(), null);
            return p0Var;
        }
    }

    public final List h(Context context) throws SecurityException {
        ph5.p0 p0Var = ph5.p0.f327427d;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Object systemService = context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) systemService).getRunningTasks(Integer.MAX_VALUE);
            return runningTasks == null ? p0Var : runningTasks;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "getRunningTasks err: " + e16.getMessage(), null);
            return p0Var;
        }
    }

    public final boolean i(Context context) {
        int iE;
        kotlin.jvm.internal.o.g(context, "context");
        try {
            Object systemService = context.getSystemService("usagestats");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
            return ((UsageStatsManager) systemService).isAppInactive(context.getPackageName());
        } catch (Exception unused) {
            return Build.VERSION.SDK_INT >= 28 && (iE = e(context)) >= 0 && iE >= 40;
        }
    }

    public final boolean j(String procName) {
        kotlin.jvm.internal.o.g(procName, "procName");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.d(context);
        Iterator it = ((ArrayList) zg.c.n(context)).iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(procName, ((f4.d) it.next()).f225779b)) {
                return true;
            }
        }
        return false;
    }

    public final void k(boolean z16) {
        if (z16) {
            k4 k4Var = k4.f231100a;
            if (((Boolean) k4.f231101b.getValue()).booleanValue() && com.tencent.mm.sdk.platformtools.a3.q()) {
                r4.G().putBoolean("key_process_track_starting", true);
            }
        } else {
            k4.f231100a.a();
        }
        l(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "notify other proc to update mainProcStandby: " + z16, null);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        List listN = zg.c.n(context);
        StringBuilder sb6 = new StringBuilder("curr proc count=");
        ArrayList arrayList = (ArrayList) listN;
        sb6.append(arrayList.size());
        sb6.append(", list=");
        sb6.append(listN);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", sb6.toString(), null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            f4.d dVar = (f4.d) it.next();
            if (!kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, dVar.f225779b)) {
                com.tencent.mm.ipcinvoker.d0.d((String) dVar.f225779b, new IPCBoolean(z16), c1.class, null);
            }
        }
    }

    public final void l(boolean z16) {
        if (!z16 || a3.f254075d.a().m()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "#updateMainProcStandbyLocal: " + z16, null);
            com.tencent.mm.sdk.platformtools.a3.f181967h = z16;
            synchronized (f()) {
                if (!f().isEmpty()) {
                    ((rd5.t0) rd5.t0.f344539d).g(new o1(this, z16));
                }
            }
        }
    }

    public final void m(boolean z16) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "#updateQuietLaunchingDirectly: " + z16, null);
            this.f254165c = z16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", "notify other proc to update quietLaunch: " + z16, null);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            List listN = zg.c.n(context);
            StringBuilder sb6 = new StringBuilder("curr proc count=");
            ArrayList arrayList = (ArrayList) listN;
            sb6.append(arrayList.size());
            sb6.append(", list=");
            sb6.append(listN);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Manager", sb6.toString(), null);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                f4.d dVar = (f4.d) it.next();
                if (!kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, dVar.f225779b)) {
                    com.tencent.mm.ipcinvoker.d0.d((String) dVar.f225779b, new IPCBoolean(z16), f1.class, null);
                }
            }
        }
    }
}
