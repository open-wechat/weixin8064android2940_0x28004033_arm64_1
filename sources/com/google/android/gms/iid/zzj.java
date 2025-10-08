package com.google.android.gms.iid;

import android.util.Log;

/* loaded from: classes11.dex */
final class zzj implements Runnable {
    private final /* synthetic */ zzg zzbj;
    private final /* synthetic */ zzi zzbk;

    public zzj(zzi zziVar, zzg zzgVar) {
        this.zzbk = zziVar;
        this.zzbj = zzgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Log.isLoggable("EnhancedIntentService", 3);
        this.zzbk.zzbi.handleIntent(this.zzbj.intent);
        this.zzbj.finish();
    }
}
