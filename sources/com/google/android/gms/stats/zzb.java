package com.google.android.gms.stats;

/* loaded from: classes11.dex */
final class zzb implements Runnable {
    private final /* synthetic */ WakeLock zzaei;

    public zzb(WakeLock wakeLock) {
        this.zzaei = wakeLock;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzaei.zzn(0);
    }
}
