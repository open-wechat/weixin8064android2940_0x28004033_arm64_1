package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzen implements Runnable {
    private final /* synthetic */ zzhi zzafk;
    private final /* synthetic */ zzem zzafl;

    public zzen(zzem zzemVar, zzhi zzhiVar) {
        this.zzafl = zzemVar;
        this.zzafk = zzhiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzafk.zzgd();
        if (zzgg.isMainThread()) {
            this.zzafk.zzgd().zzc(this);
            return;
        }
        boolean zZzef = this.zzafl.zzef();
        zzem.zza(this.zzafl, 0L);
        if (zZzef) {
            this.zzafl.run();
        }
    }
}
