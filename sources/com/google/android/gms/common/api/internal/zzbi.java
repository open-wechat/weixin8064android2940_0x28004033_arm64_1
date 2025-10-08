package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.GoogleApiManager;

/* loaded from: classes11.dex */
final class zzbi implements Runnable {
    private final /* synthetic */ GoogleApiManager.zza zzkk;

    public zzbi(GoogleApiManager.zza zzaVar) {
        this.zzkk = zzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzkk.zzbj();
    }
}
