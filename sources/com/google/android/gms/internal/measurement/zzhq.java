package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzhq implements Runnable {
    private final /* synthetic */ zzhk zzanw;
    private final /* synthetic */ long zzaoa;

    public zzhq(zzhk zzhkVar, long j16) {
        this.zzanw = zzhkVar;
        this.zzaoa = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzhk zzhkVar = this.zzanw;
        long j16 = this.zzaoa;
        zzhkVar.zzab();
        zzhkVar.zzch();
        zzhkVar.zzge().zzis().log("Resetting analytics data (FE)");
        zzhkVar.zzgc().zzkj();
        if (zzhkVar.zzgg().zzba(zzhkVar.zzfv().zzah())) {
            zzhkVar.zzgf().zzajz.set(j16);
        }
        boolean zIsEnabled = zzhkVar.zzacw.isEnabled();
        if (!zzhkVar.zzgg().zzhg()) {
            zzhkVar.zzgf().zzh(!zIsEnabled);
        }
        zzhkVar.zzfx().resetAnalyticsData();
        zzhkVar.zzanu = !zIsEnabled;
    }
}
