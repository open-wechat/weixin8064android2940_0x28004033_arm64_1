package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzhe implements Runnable {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzgn zzanf;

    public zzhe(zzgn zzgnVar, zzdz zzdzVar) {
        this.zzanf = zzgnVar;
        this.zzane = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanf.zzajp.zzkx();
        this.zzanf.zzajp.zzf(this.zzane);
    }
}
