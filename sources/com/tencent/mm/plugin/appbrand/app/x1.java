package com.tencent.mm.plugin.appbrand.app;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI2;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI3;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPreLoadingUI4;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class x1 implements s1 {

    /* renamed from: b */
    public static final x1 f70982b = new x1();

    /* renamed from: c */
    public static final Map f70983c = ph5.c1.j(new oh5.l(AppBrandPreLoadingUI.class.getName(), ":appbrand0"), new oh5.l(AppBrandPreLoadingUI1.class.getName(), ":appbrand1"), new oh5.l(AppBrandPreLoadingUI2.class.getName(), ":appbrand2"), new oh5.l(AppBrandPreLoadingUI3.class.getName(), ":appbrand3"), new oh5.l(AppBrandPreLoadingUI4.class.getName(), ":appbrand4"));

    @Override // com.tencent.mm.plugin.appbrand.app.s1
    public boolean a(ActivityManager.AppTask appTask) {
        ActivityManager.RecentTaskInfo taskInfo;
        Intent intent;
        ComponentName component;
        kotlin.jvm.internal.o.g(appTask, "appTask");
        if (!a2.f70665i) {
            return false;
        }
        try {
            taskInfo = appTask.getTaskInfo();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandZombieTaskKiller", "ZombieTaskPredicateForDeadProcess.isZombieTask get exception " + th6, null);
            return false;
        }
        if (taskInfo != null && (intent = taskInfo.baseIntent) != null && (component = intent.getComponent()) != null) {
            if (((String) f70983c.get(component.getClassName())) != null) {
                if (!a2.f70666m) {
                    return false;
                }
                Integer numDa = a2.da(a2.f70660d, appTask);
                if (numDa != null) {
                    int iIntValue = numDa.intValue();
                    t0.d dVar = a2.f70671r;
                    synchronized (dVar) {
                        if (dVar.contains(Integer.valueOf(iIntValue))) {
                            return false;
                        }
                    }
                }
                return !com.tencent.mm.sdk.platformtools.a3.r(com.tencent.mm.sdk.platformtools.a3.f181961b + r3);
            }
            PackageManager packageManager = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Object obj = u3.j.f369215a;
            ActivityManager activityManager = (ActivityManager) u3.f.b(context, ActivityManager.class);
            if (activityManager == null) {
                return false;
            }
            ActivityInfo activityInfo = packageManager.getActivityInfo(component, 128);
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            kotlin.jvm.internal.o.f(runningAppProcesses, "getRunningAppProcesses(...)");
            Iterator<T> it = runningAppProcesses.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(((ActivityManager.RunningAppProcessInfo) it.next()).processName, activityInfo.processName)) {
                    return false;
                }
            }
            try {
                ActivityManager.RecentTaskInfo taskInfo2 = appTask.getTaskInfo();
                if (taskInfo2 != null) {
                    ComponentName componentName = taskInfo2.topActivity;
                    if (taskInfo2.numActivities != 1 && componentName != null) {
                        ActivityInfo activityInfo2 = packageManager.getActivityInfo(componentName, 128);
                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses2 = activityManager.getRunningAppProcesses();
                        kotlin.jvm.internal.o.f(runningAppProcesses2, "getRunningAppProcesses(...)");
                        Iterator<T> it5 = runningAppProcesses2.iterator();
                        while (it5.hasNext()) {
                            if (kotlin.jvm.internal.o.b(((ActivityManager.RunningAppProcessInfo) it5.next()).processName, activityInfo2.processName)) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandZombieTaskKiller", "ZombieTaskPredicateForDeadProcess.isZombieTask get exception for reading topActivity, " + th7, null);
            }
            return true;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandZombieTaskKiller", "ZombieTaskPredicateForDeadProcess.isZombieTask get exception " + th6, null);
            return false;
        }
        return false;
    }
}
