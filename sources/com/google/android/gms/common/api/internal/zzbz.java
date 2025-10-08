package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes11.dex */
final class zzbz implements Runnable {
    private final /* synthetic */ zzby zzlx;

    public zzbz(zzby zzbyVar) {
        this.zzlx = zzbyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzlx.zzlw.zzg(new ConnectionResult(4));
    }
}
