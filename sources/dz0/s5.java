package dz0;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public final class s5 implements com.tencent.mm.app.e5 {
    @Override // com.tencent.mm.app.e5
    public void S0(String str) {
        com.tencent.mm.plugin.finder.service.l3 l3Var = (com.tencent.mm.plugin.finder.service.l3) bv4.n0.c(com.tencent.mm.plugin.finder.service.l3.class);
        l3Var.f118676f = true;
        Set set = l3Var.f118685r;
        kotlin.jvm.internal.o.d(set);
        ah0.v.T(0L, new com.tencent.mm.plugin.finder.service.j3(l3Var, (AppCompatActivity) ph5.n0.h0(set)));
    }

    @Override // com.tencent.mm.app.e5
    public void d6(String str) {
        Activity activity;
        ActivityManager activityManager;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        String className;
        com.tencent.mm.plugin.finder.service.l3 l3Var = (com.tencent.mm.plugin.finder.service.l3) bv4.n0.c(com.tencent.mm.plugin.finder.service.l3.class);
        l3Var.f118674d = false;
        l3Var.f118676f = false;
        if (!l3Var.f118675e) {
            if (l3Var.f118683p <= 0 || l3Var.sa() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkClearFinderTask: do not clean, finderBackgroundTimestamp=" + l3Var.f118683p + ", cleanMultiTaskThreshold=" + l3Var.sa(), null);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis() - l3Var.f118683p;
                com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkClearFinderTask: timeDiff=" + jCurrentTimeMillis + ", cleanThreshold=" + (l3Var.sa() * 1000), null);
                if (jCurrentTimeMillis > l3Var.sa() * 1000) {
                    try {
                        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                        activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "checkClearFinderTask: ams is dead", th6);
                    }
                    boolean zEquals = (activityManager == null || (runningTasks = activityManager.getRunningTasks(1)) == null || (runningTaskInfo = (ActivityManager.RunningTaskInfo) ph5.n0.X(runningTasks)) == null || (componentName = runningTaskInfo.baseActivity) == null || (className = componentName.getClassName()) == null) ? false : className.equals(kotlin.jvm.internal.i0.a(FinderHomeAffinityUI.class).d());
                    if (zEquals) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkClearFinderTask: finder task foreground, do not clean", null);
                    } else {
                        try {
                            Set enterFinderActivity = l3Var.f118686s;
                            kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
                            Object obj = null;
                            for (Object obj2 : enterFinderActivity) {
                                AppCompatActivity appCompatActivity = (AppCompatActivity) obj2;
                                kotlin.jvm.internal.o.d(appCompatActivity);
                                if (l3Var.ga(appCompatActivity)) {
                                    obj = obj2;
                                }
                            }
                            AppCompatActivity appCompatActivity2 = (AppCompatActivity) obj;
                            if (appCompatActivity2 != null) {
                                appCompatActivity2.setResult(0);
                                appCompatActivity2.finishAffinity();
                                com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkClearFinderTask: clean success", null);
                                ah0.v.T(0L, new com.tencent.mm.plugin.finder.service.d3(l3Var));
                            }
                        } catch (Throwable th7) {
                            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "checkClearFinderTask1: crash,", th7);
                            ah0.z.a(np2.b.f313277b, "clearFinderTaskCrash1", false, null, null, false, false, new com.tencent.mm.plugin.finder.service.e3(th7), 60, null);
                        }
                    }
                }
            }
        }
        WeakReference weakReference = l3Var.f118688u;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null || !(activity instanceof MMFinderUI)) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(pp2.aa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((bl2.p) ((pp2.aa) mVarC)).da(activity, true);
    }
}
