package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
abstract class zzhh extends zzhg {
    private boolean zzvo;

    public zzhh(zzgl zzglVar) {
        super(zzglVar);
        this.zzacw.zzb(this);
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

    public void zzih() {
    }

    public final void zzjw() {
        if (this.zzvo) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzih();
        this.zzacw.zzju();
        this.zzvo = true;
    }

    public final void zzm() {
        if (this.zzvo) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (zzhf()) {
            return;
        }
        this.zzacw.zzju();
        this.zzvo = true;
    }
}
