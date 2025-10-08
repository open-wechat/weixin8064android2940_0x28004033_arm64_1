package com.tencent.mm.storage;

import android.os.Process;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;

/* loaded from: classes10.dex */
public final class p9 implements com.tencent.mm.app.p2 {
    @Override // com.tencent.mm.app.p2
    public void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "isScreenOff : " + z16 + ", mCreateIndexThreadRunning = " + s9.f183780a, null);
        if (z16) {
            StringBuilder sb6 = new StringBuilder("mTaskQueue.size = ");
            ConcurrentLinkedQueue concurrentLinkedQueue = s9.f183781b;
            sb6.append(concurrentLinkedQueue.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", sb6.toString(), null);
            if (s9.f183780a || concurrentLinkedQueue.isEmpty()) {
                return;
            }
            s9.f183780a = true;
            o9 o9Var = o9.f183671d;
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, 1);
            calendar.set(11, 2);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            long jCurrentTimeMillis = (timeInMillis - System.currentTimeMillis()) + com.tencent.mm.sdk.platformtools.x8.Q(600000, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "targetTimeStamp = " + timeInMillis, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "delayTime = " + jCurrentTimeMillis, null);
            s9.f183782c = ((rd5.t0) rd5.t0.f344539d).k(o9Var, jCurrentTimeMillis, "Silent-Task-Thread");
            return;
        }
        try {
            if (s9.f183780a) {
                s9.f183780a = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "delayTask canceled", null);
                Future future = s9.f183782c;
                if (future != null) {
                    future.cancel(true);
                }
                if (xu4.f.f427807p) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "isVacuuming, kill self", null);
                    ql3.f.INSTANCE.c(25824, "", "", 0, 0, 0, "wakeup-kill", 0, 0, 0, 0, 0, 0);
                    int iMyPid = Process.myPid();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(iMyPid));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/storage/SilentTask$1", "onScreen", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/mm/storage/SilentTask$1", "onScreen", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "delayTask cancel error : " + th6.getMessage(), null);
        }
    }
}
