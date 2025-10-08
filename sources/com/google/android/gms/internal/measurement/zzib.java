package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzib implements Runnable {
    private final /* synthetic */ zzhk zzanw;
    private final /* synthetic */ long zzaod;

    public zzib(zzhk zzhkVar, long j16) {
        this.zzanw = zzhkVar;
        this.zzaod = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanw.zzgf().zzakj.set(this.zzaod);
        this.zzanw.zzge().zzis().zzg("Session timeout duration set", Long.valueOf(this.zzaod));
    }
}
