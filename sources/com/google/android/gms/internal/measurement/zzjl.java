package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzjl implements Runnable {
    private final /* synthetic */ long zzadj;
    private final /* synthetic */ zzjh zzapx;

    public zzjl(zzjh zzjhVar, long j16) {
        this.zzapx = zzjhVar;
        this.zzadj = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzapx.zzag(this.zzadj);
    }
}
