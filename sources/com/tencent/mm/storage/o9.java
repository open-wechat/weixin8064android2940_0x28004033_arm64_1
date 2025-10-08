package com.tencent.mm.storage;

import java.util.Calendar;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes10.dex */
public final class o9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final o9 f183671d = new o9();

    @Override // java.lang.Runnable
    public final void run() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 4);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (System.currentTimeMillis() < calendar.getTimeInMillis()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "executeTask!", null);
            boolean z16 = s9.f183780a;
            long j16 = 600000;
            while (true) {
                ConcurrentLinkedQueue concurrentLinkedQueue = s9.f183781b;
                if (concurrentLinkedQueue.isEmpty() || !s9.f183780a || j16 <= 0) {
                    break;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "mTaskRunnableQueue, mTaskQueue.size = " + concurrentLinkedQueue.size(), null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                q9 q9Var = (q9) concurrentLinkedQueue.poll();
                if (q9Var != null) {
                    Runnable runnable = q9Var.f183709a;
                    if (runnable != null) {
                        runnable.run();
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", "mTaskRunnableQueue, [" + q9Var.f183710b + "], duration = " + jCurrentTimeMillis2, null);
                    j16 -= jCurrentTimeMillis2;
                    StringBuilder sb6 = new StringBuilder("remainingTime = ");
                    sb6.append(j16);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SilentTask", sb6.toString(), null);
                }
            }
        }
        s9.f183780a = false;
    }
}
