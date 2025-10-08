package com.tencent.mm.plugin.appbrand.app;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;

@cv4.b
/* loaded from: classes8.dex */
public final class a2 extends bv4.w implements yr.t3 {

    /* renamed from: q */
    public static long f70670q;

    /* renamed from: d */
    public static final a2 f70660d = new a2();

    /* renamed from: e */
    public static final long f70661e = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: f */
    public static final boolean f70662f = true;

    /* renamed from: g */
    public static final boolean f70663g = true;

    /* renamed from: h */
    public static final boolean f70664h = true;

    /* renamed from: i */
    public static final boolean f70665i = true;

    /* renamed from: m */
    public static final boolean f70666m = true;

    /* renamed from: n */
    public static boolean f70667n = true;

    /* renamed from: o */
    public static final AtomicBoolean f70668o = new AtomicBoolean(false);

    /* renamed from: p */
    public static final AtomicBoolean f70669p = new AtomicBoolean(false);

    /* renamed from: r */
    public static final t0.d f70671r = new t0.d(0);

    /* renamed from: s */
    public static final com.tencent.mm.ipcinvoker.s0 f70672s = y1.f70986a;

    public static final void aa(a2 a2Var, n1 n1Var) {
        List<ActivityManager.AppTask> appTasks;
        Object objM311constructorimpl;
        a2Var.getClass();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object obj = u3.j.f369215a;
        ActivityManager activityManager = (ActivityManager) u3.f.b(context, ActivityManager.class);
        int i16 = 0;
        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
            for (ActivityManager.AppTask appTask : appTasks) {
                ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
                String strGa = taskInfo != null ? f70660d.ga(taskInfo) : null;
                if (m1.f70834a.a(appTask)) {
                    s1.f70912a.getClass();
                    if (((s1) ((oh5.n) r1.f70906b).getValue()).a(appTask)) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            appTask.finishAndRemoveTask();
                            objM311constructorimpl = Result.m311constructorimpl(Boolean.TRUE);
                        } catch (Throwable th6) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandZombieTaskKiller", "kill ZombieTask:" + strGa + ", result:" + ((Object) Result.m319toStringimpl(objM311constructorimpl)), null);
                        i16++;
                    }
                }
            }
        }
        if (i16 > 0) {
            a2Var.Ba(n1Var, i16);
        }
    }

    public static final Integer da(a2 a2Var, ActivityManager.AppTask appTask) {
        a2Var.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
            if (taskInfo != null) {
                return Integer.valueOf(taskInfo.taskId);
            }
        } else {
            ActivityManager.RecentTaskInfo taskInfo2 = appTask.getTaskInfo();
            if (taskInfo2 != null) {
                return Integer.valueOf(taskInfo2.id);
            }
        }
        return null;
    }

    public static final void ya(n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        if (!f70668o.getAndSet(true)) {
            f70660d.sa();
        }
        if (f70665i && !f70669p.getAndSet(true)) {
            String[] strArr = rg0.j1.f345510l;
            for (int i16 = 0; i16 < 5; i16++) {
                com.tencent.mm.ipcinvoker.d0.a(com.tencent.mm.sdk.platformtools.a3.f181961b + strArr[i16], f70672s);
            }
        }
        if (scene != n1.f70852i) {
            long j16 = f70670q;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 < f70661e) {
                return;
            }
        }
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        f70670q = SystemClock.elapsedRealtime();
        ((rd5.t0) rd5.t0.f344539d).h(new z1(scene), "MicroMsg.AppBrandZombieTaskKiller");
    }

    public final void Ba(n1 n1Var, int i16) {
        int i17 = n1Var.f70856d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandZombieTaskKiller", "reportIDKey ID:1761, key:" + i17 + ", count:" + i16, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B((long) 1761, (long) i17, (long) i16);
    }

    public final void fa(AppBrandInitConfigWC cfg, String str) {
        Object objM311constructorimpl;
        Intent intent;
        ComponentName component;
        kotlin.jvm.internal.o.g(cfg, "cfg");
        if (!f70668o.getAndSet(true)) {
            sa();
        }
        if (f70667n) {
            try {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                Object obj = u3.j.f369215a;
                ActivityManager activityManager = (ActivityManager) u3.f.b(context, ActivityManager.class);
                List<ActivityManager.AppTask> appTasks = activityManager != null ? activityManager.getAppTasks() : null;
                if (appTasks == null) {
                    appTasks = ph5.p0.f327427d;
                }
                for (ActivityManager.AppTask appTask : appTasks) {
                    ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
                    if (kotlin.jvm.internal.o.b(str, (taskInfo == null || (intent = taskInfo.baseIntent) == null || (component = intent.getComponent()) == null) ? null : component.getClassName())) {
                        if (m1.f70834a.a(appTask)) {
                            ActivityManager.RecentTaskInfo taskInfo2 = appTask.getTaskInfo();
                            String strGa = taskInfo2 != null ? ga(taskInfo2) : null;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                appTask.finishAndRemoveTask();
                                objM311constructorimpl = Result.m311constructorimpl(Boolean.TRUE);
                            } catch (Throwable th6) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandZombieTaskKiller", "checkIfKillZombieTaskBeforeStartAppBrandUI for appId:" + cfg.f72848d + ", kill ZombieTask:" + strGa + ", result:" + ((Object) Result.m319toStringimpl(objM311constructorimpl)), null);
                            Ba(n1.f70854n, 1);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandZombieTaskKiller", "checkIfKillZombieTaskBeforeStartAppBrandUI for appId:" + cfg.f72848d + ", detect ZombieTask get exception:" + Log.getStackTraceString(th7), null);
            }
        }
    }

    public final String ga(ActivityManager.RecentTaskInfo recentTaskInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            String string = recentTaskInfo.toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        try {
            return "RecentTaskInfo{id=" + recentTaskInfo.id + " persistentId=" + recentTaskInfo.persistentId + " baseIntent=" + recentTaskInfo.baseIntent + " baseActivity=" + recentTaskInfo.baseActivity + " topActivity=" + recentTaskInfo.topActivity + " origActivity=" + recentTaskInfo.origActivity + " numActivities=" + recentTaskInfo.numActivities + '}';
        } catch (Throwable unused) {
            String string2 = recentTaskInfo.toString();
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
    }

    public void ma(String str) {
        List<ActivityManager.AppTask> appTasks;
        Object objM311constructorimpl;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object obj = u3.j.f369215a;
        ActivityManager activityManager = (ActivityManager) u3.f.b(context, ActivityManager.class);
        if (activityManager == null || (appTasks = activityManager.getAppTasks()) == null) {
            return;
        }
        for (ActivityManager.AppTask appTask : appTasks) {
            try {
                ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
                String strGa = taskInfo != null ? f70660d.ga(taskInfo) : null;
                if (m1.f70834a.a(appTask)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        appTask.finishAndRemoveTask();
                        objM311constructorimpl = Result.m311constructorimpl(Boolean.TRUE);
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandZombieTaskKiller", "kill AppBrand task:" + strGa + " for " + str + ", result:" + ((Object) Result.m319toStringimpl(objM311constructorimpl)), null);
                }
            } catch (RuntimeException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandZombieTaskKiller", "forceKillAllAppBrandTasks(" + str + ") dump task failed " + e16, null);
            }
        }
    }

    public final void sa() {
        AtomicBoolean atomicBoolean = f70668o;
        try {
            f70667n = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_appbrand_check_kill_zombie_task_before_start_ui, f70667n);
        } finally {
            atomicBoolean.set(true);
        }
    }
}
