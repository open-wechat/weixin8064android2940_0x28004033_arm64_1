package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzdx implements Runnable {
    private final /* synthetic */ long zzadj;
    private final /* synthetic */ zzdu zzadk;

    public zzdx(zzdu zzduVar, long j16) {
        this.zzadk = zzduVar;
        this.zzadj = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzadk.zzl(this.zzadj);
    }
}
