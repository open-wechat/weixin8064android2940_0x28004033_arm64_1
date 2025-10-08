package com.tencent.mm.app;

import android.app.ActivityManager;
import android.os.Process;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;

/* loaded from: classes10.dex */
public final /* synthetic */ class v3$$b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            ActivityManager activityManager = (ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            if (activityManager == null) {
                return;
            }
            int i16 = 25;
            while (i16 > 0) {
                i16--;
                List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                if (processesInErrorState != null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMCrashReporter", "errorStateInfos.size = " + processesInErrorState.size(), null);
                    for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                        if (processErrorStateInfo.pid == Process.myPid()) {
                            vi.j.c("MicroMsg.MMCrashReporter", "ANR error sate condition = %d", Integer.valueOf(processErrorStateInfo.condition));
                            vi.j.c("MicroMsg.MMCrashReporter", "ANR error sate longMsg = %s", processErrorStateInfo.longMsg);
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMCrashReporter", "errorStateInfos == null", null);
                }
                Thread.sleep(1000L);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMCrashReporter", "get errorStateInfos error : " + th6.getMessage(), null);
        }
    }
}
