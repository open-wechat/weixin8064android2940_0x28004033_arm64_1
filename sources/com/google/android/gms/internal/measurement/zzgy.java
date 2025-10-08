package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzgy implements Runnable {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzgn zzanf;
    private final /* synthetic */ zzeu zzank;

    public zzgy(zzgn zzgnVar, zzeu zzeuVar, zzdz zzdzVar) {
        this.zzanf = zzgnVar;
        this.zzank = zzeuVar;
        this.zzane = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanf.zzajp.zzkx();
        this.zzanf.zzajp.zzb(this.zzank, this.zzane);
    }
}
