package com.google.android.gms.common.api.internal;

/* loaded from: classes11.dex */
abstract class zzat implements Runnable {
    private final /* synthetic */ zzaj zzhv;

    private zzat(zzaj zzajVar) {
        this.zzhv = zzajVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.zzhv.zzga.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    zzaq();
                }
            } catch (RuntimeException e16) {
                this.zzhv.zzhf.zzb(e16);
            }
        } finally {
            this.zzhv.zzga.unlock();
        }
    }

    public abstract void zzaq();

    public /* synthetic */ zzat(zzaj zzajVar, zzak zzakVar) {
        this(zzajVar);
    }
}
