package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzdw implements Runnable {
    private final /* synthetic */ String zzadi;
    private final /* synthetic */ long zzadj;
    private final /* synthetic */ zzdu zzadk;

    public zzdw(zzdu zzduVar, String str, long j16) {
        this.zzadk = zzduVar;
        this.zzadi = str;
        this.zzadj = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzadk.zzb(this.zzadi, this.zzadj);
    }
}
