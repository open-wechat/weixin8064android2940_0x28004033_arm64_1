package com.google.android.gms.common.util.concurrent;

import android.os.Process;

/* loaded from: classes11.dex */
final class zza implements Runnable {
    private final int priority;
    private final Runnable zzaax;

    public zza(Runnable runnable, int i16) {
        this.zzaax = runnable;
        this.priority = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(this.priority);
        this.zzaax.run();
    }
}
