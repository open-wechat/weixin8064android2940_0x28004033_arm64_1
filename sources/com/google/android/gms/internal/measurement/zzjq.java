package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
abstract class zzjq extends zzjp {
    private boolean zzvo;

    public zzjq(zzjr zzjrVar) {
        super(zzjrVar);
        this.zzajp.zzb(this);
    }

    public final boolean isInitialized() {
        return this.zzvo;
    }

    public final void zzch() {
        if (!isInitialized()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public abstract boolean zzhf();

    public final void zzm() {
        if (this.zzvo) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzhf();
        this.zzajp.zzkz();
        this.zzvo = true;
    }
}
