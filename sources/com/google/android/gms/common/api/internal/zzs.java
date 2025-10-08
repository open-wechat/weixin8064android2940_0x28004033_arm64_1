package com.google.android.gms.common.api.internal;

/* loaded from: classes11.dex */
final class zzs implements Runnable {
    private final /* synthetic */ zzr zzgc;

    public zzs(zzr zzrVar) {
        this.zzgc = zzrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzgc.zzga.lock();
        try {
            this.zzgc.zzaa();
        } finally {
            this.zzgc.zzga.unlock();
        }
    }
}
