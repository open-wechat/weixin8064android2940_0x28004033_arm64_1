package com.tencent.matrix.lifecycle.owners;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ComponentName f34128d;

    public e(i iVar, ComponentName componentName) {
        this.f34128d = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<ActivityManager.RunningServiceInfo> runningServices;
        try {
            ForegroundServiceLifecycleOwner foregroundServiceLifecycleOwner = ForegroundServiceLifecycleOwner.INSTANCE;
            ActivityManager activityManager = ForegroundServiceLifecycleOwner.activityManager;
            if (activityManager == null || (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) == null) {
                return;
            }
            ArrayList<ActivityManager.RunningServiceInfo> arrayList = new ArrayList();
            for (Object obj : runningServices) {
                ActivityManager.RunningServiceInfo runningServiceInfo = (ActivityManager.RunningServiceInfo) obj;
                if (runningServiceInfo.pid == Process.myPid() && runningServiceInfo.uid == Process.myUid() && kotlin.jvm.internal.o.b(runningServiceInfo.service, this.f34128d) && runningServiceInfo.foreground) {
                    arrayList.add(obj);
                }
            }
            for (ActivityManager.RunningServiceInfo runningServiceInfo2 : arrayList) {
                vi.j.c("Matrix.lifecycle.FgService", "service turned fg when create: " + runningServiceInfo2.service, new Object[0]);
                ForegroundServiceLifecycleOwner foregroundServiceLifecycleOwner2 = ForegroundServiceLifecycleOwner.INSTANCE;
                d dVar = ForegroundServiceLifecycleOwner.fgServiceHandler;
                if (dVar != null) {
                    ComponentName componentName = runningServiceInfo2.service;
                    kotlin.jvm.internal.o.f(componentName, "it.service");
                    dVar.b(componentName);
                }
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.lifecycle.FgService", th6, "", new Object[0]);
        }
    }
}
