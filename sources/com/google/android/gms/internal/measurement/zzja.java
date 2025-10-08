package com.google.android.gms.internal.measurement;

import android.content.ComponentName;

/* loaded from: classes11.dex */
final class zzja implements Runnable {
    private final /* synthetic */ zziw zzapn;

    public zzja(zziw zziwVar) {
        this.zzapn = zziwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzapn.zzape.onServiceDisconnected(new ComponentName(this.zzapn.zzape.getContext(), "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
