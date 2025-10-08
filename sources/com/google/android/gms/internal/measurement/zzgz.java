package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzgz implements Runnable {
    private final /* synthetic */ zzgn zzanf;
    private final /* synthetic */ String zzanj;
    private final /* synthetic */ zzeu zzank;

    public zzgz(zzgn zzgnVar, zzeu zzeuVar, String str) {
        this.zzanf = zzgnVar;
        this.zzank = zzeuVar;
        this.zzanj = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanf.zzajp.zzkx();
        this.zzanf.zzajp.zzc(this.zzank, this.zzanj);
    }
}
