package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzgo implements Runnable {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzgn zzanf;

    public zzgo(zzgn zzgnVar, zzdz zzdzVar) {
        this.zzanf = zzgnVar;
        this.zzane = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanf.zzajp.zzkx();
        this.zzanf.zzajp.zze(this.zzane);
    }
}
