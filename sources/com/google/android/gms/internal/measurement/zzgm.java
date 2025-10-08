package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzgm implements Runnable {
    private final /* synthetic */ zzhj zzana;
    private final /* synthetic */ zzgl zzanb;

    public zzgm(zzgl zzglVar, zzhj zzhjVar) {
        this.zzanb = zzglVar;
        this.zzana = zzhjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanb.zza(this.zzana);
        this.zzanb.start();
    }
}
