package com.tencent.mm.app;

import android.app.ActivityManager;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Collections;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class s5 implements Callable {

    /* renamed from: d */
    public final /* synthetic */ g6 f51171d;

    public s5(g6 g6Var) {
        this.f51171d = g6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    @Override // java.util.concurrent.Callable
    public Object call() {
        String strEmptyList = "[tomys] Fail to get ActivityManager, return empty for RunningAppProcessInfo list.";
        try {
            ActivityManager activityManager = (ActivityManager) this.f51171d.f50803e.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            if (activityManager == null) {
                b5.c("MicroMsg.StartupCostReporter", "[tomys] Fail to get ActivityManager, return empty for RunningAppProcessInfo list.", new Object[0]);
                strEmptyList = Collections.emptyList();
            } else {
                ?? runningAppProcesses = activityManager.getRunningAppProcesses();
                strEmptyList = runningAppProcesses != null ? runningAppProcesses : Collections.emptyList();
            }
            return strEmptyList;
        } catch (Throwable th6) {
            if (!(th6 instanceof InterruptedException)) {
                b5.d("MicroMsg.StartupCostReporter", th6, strEmptyList, new Object[0]);
            }
            return Collections.emptyList();
        }
    }
}
