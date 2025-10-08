package com.google.android.gms.tasks;

/* loaded from: classes11.dex */
final class zzh implements Runnable {
    private final /* synthetic */ zzg zzafr;

    public zzh(zzg zzgVar) {
        this.zzafr = zzgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzafr.mLock) {
            if (this.zzafr.zzafq != null) {
                this.zzafr.zzafq.onCanceled();
            }
        }
    }
}
