package com.tencent.matrix.lifecycle.supervisor;

import android.app.ActivityManager;
import android.os.Process;
import com.tencent.matrix.lifecycle.owners.ForegroundServiceLifecycleOwner;
import com.tencent.matrix.lifecycle.owners.OverlayWindowLifecycleOwner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f34277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProcessToken f34278e;

    public q(r rVar, ProcessToken processToken) {
        this.f34277d = rVar;
        this.f34278e = processToken;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object[] array;
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        if (com.tencent.matrix.lifecycle.owners.f0.f34146o.active() || ForegroundServiceLifecycleOwner.INSTANCE.hasForegroundService() || OverlayWindowLifecycleOwner.INSTANCE.hasVisibleWindow()) {
            String strA = v.a(v.f34296f);
            try {
                d0.f34247k.getClass();
                j jVar = d0.f34242f;
                if (jVar != null) {
                    jVar.C9(this.f34278e);
                }
            } catch (Throwable th6) {
                vi.j.d(strA, th6, "", new Object[0]);
            }
            vi.j.c(d0.f34247k.b(), "recheck: process is on foreground", new Object[0]);
            return;
        }
        String strA2 = v.a(v.f34296f);
        try {
            d0.f34247k.getClass();
            j jVar2 = d0.f34242f;
            if (jVar2 != null) {
                jVar2.Jd(this.f34278e);
            }
        } catch (Throwable th7) {
            vi.j.d(strA2, th7, "", new Object[0]);
        }
        d0 d0Var = d0.f34247k;
        String strB = d0Var.b();
        StringBuilder sb6 = new StringBuilder("actual kill !!! supervisor = ");
        d0Var.getClass();
        sb6.append(d0.f34242f);
        vi.j.b(strB, sb6.toString(), new Object[0]);
        String strB2 = vi.m.b(this.f34277d.f34281f);
        kotlin.jvm.internal.o.f(strB2, "MatrixUtil.getProcessName(app)");
        ActivityManager activityManager = com.tencent.matrix.lifecycle.owners.f0.f34134c;
        if (activityManager == null) {
            throw new IllegalStateException("NOT initialized yet");
        }
        ActivityManager.AppTask[] appTaskArr = new ActivityManager.AppTask[0];
        try {
            kotlin.jvm.internal.o.d(activityManager);
            List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
            kotlin.jvm.internal.o.f(appTasks, "activityManager!!.appTasks");
            ArrayList arrayList = new ArrayList();
            for (Object obj : appTasks) {
                ActivityManager.AppTask it = (ActivityManager.AppTask) obj;
                com.tencent.matrix.lifecycle.owners.f0 f0Var = com.tencent.matrix.lifecycle.owners.f0.f34155x;
                kotlin.jvm.internal.o.f(it, "it");
                ActivityManager.RecentTaskInfo taskInfo = it.getTaskInfo();
                kotlin.jvm.internal.o.f(taskInfo, "it.taskInfo");
                if (f0Var.b(taskInfo, strB2)) {
                    arrayList.add(obj);
                }
            }
            array = arrayList.toArray(new ActivityManager.AppTask[0]);
        } catch (Throwable th8) {
            vi.j.d("Matrix.ProcessLifecycle", th8, "", new Object[0]);
        }
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        appTaskArr = (ActivityManager.AppTask[]) array;
        for (ActivityManager.AppTask appTask : appTaskArr) {
            String strB3 = d0.f34247k.b();
            StringBuilder sb7 = new StringBuilder("removed task ");
            ActivityManager.RecentTaskInfo taskInfo2 = appTask.getTaskInfo();
            kotlin.jvm.internal.o.f(taskInfo2, "it.taskInfo");
            sb7.append(vi.z.a(taskInfo2));
            vi.j.b(strB3, sb7.toString(), new Object[0]);
            appTask.finishAndRemoveTask();
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(iMyPid));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/matrix/lifecycle/supervisor/ProcessSubordinate$Subordinate$dispatchKill$1$1", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/matrix/lifecycle/supervisor/ProcessSubordinate$Subordinate$dispatchKill$1$1", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
