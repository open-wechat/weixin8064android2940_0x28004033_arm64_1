package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzhz implements Runnable {
    private final /* synthetic */ zzhk zzanw;
    private final /* synthetic */ boolean zzaoc;

    public zzhz(zzhk zzhkVar, boolean z16) {
        this.zzanw = zzhkVar;
        this.zzaoc = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanw.zzi(this.zzaoc);
    }
}
