package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzih implements Runnable {
    private final /* synthetic */ zzif zzaov;
    private final /* synthetic */ zzie zzaow;

    public zzih(zzif zzifVar, zzie zzieVar) {
        this.zzaov = zzifVar;
        this.zzaow = zzieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzaov.zza(this.zzaow);
        zzif zzifVar = this.zzaov;
        zzifVar.zzaol = null;
        zzifVar.zzfx().zzb((zzie) null);
    }
}
