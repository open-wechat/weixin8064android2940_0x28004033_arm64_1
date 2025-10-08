package com.tencent.mm.plugin.appbrand.task;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.app.a2;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandFinishMessage;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes8.dex */
public class j extends com.tencent.luggage.sdk.processes.h {

    /* renamed from: h */
    public final Class f83863h;

    /* renamed from: i */
    public final Class f83864i;

    /* renamed from: j */
    public final Class f83865j;

    /* renamed from: k */
    public final Class f83866k;

    /* renamed from: l */
    public final Class f83867l;

    /* renamed from: m */
    public boolean f83868m;

    /* renamed from: n */
    public volatile boolean f83869n;

    public j(Class uiClass, Class pluginUIClass, Class keepAliveServiceClass, Class foregroundServiceClass, Class processTriggerServiceClass, Class preLoadingUIClass) {
        kotlin.jvm.internal.o.g(uiClass, "uiClass");
        kotlin.jvm.internal.o.g(pluginUIClass, "pluginUIClass");
        kotlin.jvm.internal.o.g(keepAliveServiceClass, "keepAliveServiceClass");
        kotlin.jvm.internal.o.g(foregroundServiceClass, "foregroundServiceClass");
        kotlin.jvm.internal.o.g(processTriggerServiceClass, "processTriggerServiceClass");
        kotlin.jvm.internal.o.g(preLoadingUIClass, "preLoadingUIClass");
        this.f83863h = uiClass;
        this.f83864i = pluginUIClass;
        this.f83865j = foregroundServiceClass;
        this.f83866k = processTriggerServiceClass;
        this.f83867l = preLoadingUIClass;
    }

    @Override // com.tencent.luggage.sdk.processes.h
    public void m() {
        PackageManager packageManager;
        List<ActivityManager.AppTask> appTasks;
        ComponentName component;
        Object objM311constructorimpl;
        Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) systemService).getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            String str = next.processName;
            if (str != null && kotlin.jvm.internal.o.b(str, i())) {
                m2.j("Luggage.LuggageMiniProgramProcess", "killProcess " + next.processName + " pid:" + next.pid, null);
                try {
                    int i16 = next.pid;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/luggage/sdk/processes/LuggageMiniProgramProcess", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/luggage/sdk/processes/LuggageMiniProgramProcess", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    break;
                } catch (Exception e16) {
                    m2.e("Luggage.LuggageMiniProgramProcess", "killProcess " + next.processName + " pid:" + next.pid + " error:" + e16.getMessage(), null);
                }
            }
        }
        ql3.f.INSTANCE.idkeyStat(365L, 5L, 1L, false);
        a2 a2Var = a2.f70660d;
        String strI = i();
        a2Var.getClass();
        if (strI == null || strI.length() == 0) {
            return;
        }
        Context context = a3.f181960a;
        Object obj2 = u3.j.f369215a;
        ActivityManager activityManager = (ActivityManager) u3.f.b(context, ActivityManager.class);
        if (activityManager == null || (packageManager = a3.f181960a.getPackageManager()) == null || (appTasks = activityManager.getAppTasks()) == null) {
            return;
        }
        for (ActivityManager.AppTask appTask : appTasks) {
            try {
                ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
                String strGa = taskInfo != null ? a2.f70660d.ga(taskInfo) : null;
                if (com.tencent.mm.plugin.appbrand.app.m1.f70834a.a(appTask) && (component = appTask.getTaskInfo().baseIntent.getComponent()) != null) {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(component, 128);
                    kotlin.jvm.internal.o.f(activityInfo, "getActivityInfo(...)");
                    if (kotlin.jvm.internal.o.b(activityInfo.processName, strI)) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            appTask.finishAndRemoveTask();
                            objM311constructorimpl = Result.m311constructorimpl(Boolean.TRUE);
                        } catch (Throwable th6) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                        }
                        m2.j("MicroMsg.AppBrandZombieTaskKiller", "forceKillAppBrandTaskForProcess(" + strI + ") kill AppBrand task:" + strGa + ", result:" + ((Object) Result.m319toStringimpl(objM311constructorimpl)), null);
                    }
                }
            } catch (RuntimeException e17) {
                m2.e("MicroMsg.AppBrandZombieTaskKiller", "forceKillAppBrandTaskForProcess(" + strI + ") dump task failed " + e17, null);
            }
        }
    }

    @Override // com.tencent.luggage.sdk.processes.h
    public void o(com.tencent.luggage.sdk.processes.s record) {
        kotlin.jvm.internal.o.g(record, "record");
        m2.j("MicroMsg.AppBrandMiniProgramProcess", "sendFinishMessage record:" + record + ", stack:" + Log.getStackTraceString(new Throwable()), null);
        com.tencent.luggage.sdk.processes.h.q(this, new AppBrandFinishMessage(record.f29200a, record.f29207h, false), null, 2, null);
    }

    public final long v() {
        Object obj;
        Iterator it = this.f29156a.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                com.tencent.luggage.sdk.processes.s sVar = (com.tencent.luggage.sdk.processes.s) next;
                kotlin.jvm.internal.o.e(sVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.task.AppBrandMiniProgramRecord");
                long j16 = ((n) sVar).f83892l;
                do {
                    Object next2 = it.next();
                    com.tencent.luggage.sdk.processes.s sVar2 = (com.tencent.luggage.sdk.processes.s) next2;
                    kotlin.jvm.internal.o.e(sVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.task.AppBrandMiniProgramRecord");
                    long j17 = ((n) sVar2).f83892l;
                    if (j16 < j17) {
                        next = next2;
                        j16 = j17;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        com.tencent.luggage.sdk.processes.s sVar3 = (com.tencent.luggage.sdk.processes.s) obj;
        if (sVar3 != null) {
            return ((n) sVar3).f83892l;
        }
        return 0L;
    }
}
