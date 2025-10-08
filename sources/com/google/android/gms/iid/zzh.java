package com.google.android.gms.iid;

import android.content.Intent;

/* loaded from: classes11.dex */
final class zzh implements Runnable {
    private final /* synthetic */ Intent zzbb;
    private final /* synthetic */ zzg zzbh;

    public zzh(zzg zzgVar, Intent intent) {
        this.zzbh = zzgVar;
        this.zzbb = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new StringBuilder(String.valueOf(this.zzbb.getAction()).length() + 61);
        this.zzbh.finish();
    }
}
