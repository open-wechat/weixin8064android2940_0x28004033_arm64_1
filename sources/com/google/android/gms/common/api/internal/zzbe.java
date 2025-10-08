package com.google.android.gms.common.api.internal;

/* loaded from: classes11.dex */
abstract class zzbe {
    private final zzbc zzjg;

    public zzbe(zzbc zzbcVar) {
        this.zzjg = zzbcVar;
    }

    public abstract void zzaq();

    public final void zzc(zzbd zzbdVar) {
        zzbdVar.zzga.lock();
        try {
            if (zzbdVar.zzjc == this.zzjg) {
                zzaq();
            }
        } finally {
            zzbdVar.zzga.unlock();
        }
    }
}
