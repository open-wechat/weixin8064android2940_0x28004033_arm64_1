package com.google.android.gms.common.api.internal;

/* loaded from: classes11.dex */
final class zzbm implements Runnable {
    private final /* synthetic */ zzbl zzkm;

    public zzbm(zzbl zzblVar) {
        this.zzkm = zzblVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzkm.zzkk.zzka.disconnect();
    }
}
