package com.google.android.gms.common.util.concurrent;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class NumberedThreadFactory implements ThreadFactory {
    private final int priority;
    private final ThreadFactory zzaau;
    private final String zzaav;
    private final AtomicInteger zzaaw;

    public NumberedThreadFactory(String str) {
        this(str, 0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.zzaau.newThread(new zza(runnable, this.priority));
        String str = this.zzaav;
        int andIncrement = this.zzaaw.getAndIncrement();
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 13);
        sb6.append(str);
        sb6.append("[");
        sb6.append(andIncrement);
        sb6.append("]");
        threadNewThread.setName(sb6.toString());
        return threadNewThread;
    }

    public NumberedThreadFactory(String str, int i16) {
        this.zzaaw = new AtomicInteger();
        this.zzaau = Executors.defaultThreadFactory();
        this.zzaav = (String) Preconditions.checkNotNull(str, "Name must not be null");
        this.priority = i16;
    }
}
