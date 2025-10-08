package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzia implements Runnable {
    private final /* synthetic */ zzhk zzanw;
    private final /* synthetic */ long zzaod;

    public zzia(zzhk zzhkVar, long j16) {
        this.zzanw = zzhkVar;
        this.zzaod = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanw.zzgf().zzaki.set(this.zzaod);
        this.zzanw.zzge().zzis().zzg("Minimum session duration set", Long.valueOf(this.zzaod));
    }
}
