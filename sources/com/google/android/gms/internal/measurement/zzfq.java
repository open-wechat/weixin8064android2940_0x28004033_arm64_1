package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzfq implements Runnable {
    private final /* synthetic */ boolean zzajq;
    private final /* synthetic */ zzfp zzajr;

    public zzfq(zzfp zzfpVar, boolean z16) {
        this.zzajr = zzfpVar;
        this.zzajq = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzajr.zzajp.zzm(this.zzajq);
    }
}
