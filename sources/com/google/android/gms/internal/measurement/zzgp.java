package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzgp implements Runnable {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzgn zzanf;
    private final /* synthetic */ zzed zzang;

    public zzgp(zzgn zzgnVar, zzed zzedVar, zzdz zzdzVar) {
        this.zzanf = zzgnVar;
        this.zzang = zzedVar;
        this.zzane = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanf.zzajp.zzkx();
        this.zzanf.zzajp.zzc(this.zzang, this.zzane);
    }
}
