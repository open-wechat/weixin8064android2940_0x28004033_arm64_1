package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzhc implements Runnable {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzgn zzanf;
    private final /* synthetic */ zzjx zzanl;

    public zzhc(zzgn zzgnVar, zzjx zzjxVar, zzdz zzdzVar) {
        this.zzanf = zzgnVar;
        this.zzanl = zzjxVar;
        this.zzane = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanf.zzajp.zzkx();
        this.zzanf.zzajp.zzb(this.zzanl, this.zzane);
    }
}
