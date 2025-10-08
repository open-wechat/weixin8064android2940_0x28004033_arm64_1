package com.tencent.mm.plugin.appbrand.ui;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Build;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.ui.LauncherUI;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/ad;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class ad implements com.tencent.mm.ipcinvoker.i<IPCVoid, IPCBoolean> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws SecurityException {
        LauncherUI launcherUI;
        Object next;
        if (rg0.m.s() || rg0.m.f345541x) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIAccountReleaseHandler.ICPCheckIfStartLoginUITask", "checkIfNeedManualLogin account hold, return true", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIAccountReleaseHandler.ICPCheckIfStartLoginUITask", "checkIfNeedManualLogin fallback return true", null);
        }
        boolean z16 = true;
        if (((n15.e) bv4.n0.c(n15.e.class)) != null && (launcherUI = LauncherUI.getInstance()) != null) {
            if (com.tencent.mm.sdk.platformtools.c2.c(launcherUI.getIntent(), "Intro_Switch", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIAccountReleaseHandler.ICPCheckIfStartLoginUITask", "handleRequest LauncherUI ConstantsUI.Intro.KSwitch==true", null);
            } else {
                try {
                    Object obj2 = u3.j.f369215a;
                    Object objB = u3.f.b(launcherUI, ActivityManager.class);
                    kotlin.jvm.internal.o.d(objB);
                    List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) objB).getRunningTasks(100);
                    kotlin.jvm.internal.o.f(runningTasks, "getRunningTasks(...)");
                    Iterator<T> it = runningTasks.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) next;
                        if ((Build.VERSION.SDK_INT >= 29 ? runningTaskInfo.taskId : runningTaskInfo.id) == launcherUI.getTaskId()) {
                            break;
                        }
                    }
                    ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) next;
                    if (runningTaskInfo2 != null) {
                        String[] strArr = {"LoginHistoryUI", "AccountExpiredUI", "LoginSmsUI", "LoginPasswordUI", "LoginVoiceUI", "LoginFaceUI"};
                        for (int i16 = 0; i16 < 6; i16++) {
                            String str = strArr[i16];
                            ComponentName componentName = runningTaskInfo2.topActivity;
                            String className = componentName != null ? componentName.getClassName() : null;
                            if (className == null) {
                                className = "";
                            }
                            if (wk5.i0.l(className, str, false)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIAccountReleaseHandler.ICPCheckIfStartLoginUITask", "handleRequest " + str + " already present", null);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
            z16 = false;
            break;
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(z16));
        }
    }
}
