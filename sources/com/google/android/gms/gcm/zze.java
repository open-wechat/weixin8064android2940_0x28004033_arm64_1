package com.google.android.gms.gcm;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
final class zze implements ThreadFactory {
    private final AtomicInteger zzx = new AtomicInteger(1);

    public zze(GcmTaskService gcmTaskService) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int andIncrement = this.zzx.getAndIncrement();
        StringBuilder sb6 = new StringBuilder(20);
        sb6.append("gcm-task#");
        sb6.append(andIncrement);
        Thread thread = new Thread(runnable, sb6.toString());
        thread.setPriority(4);
        return thread;
    }
}
