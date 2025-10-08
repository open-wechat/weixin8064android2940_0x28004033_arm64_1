package com.google.android.gms.internal.measurement;

import com.google.android.gms.measurement.AppMeasurement;

/* loaded from: classes14.dex */
final class zzhr implements Runnable {
    private final /* synthetic */ zzhk zzanw;
    private final /* synthetic */ AppMeasurement.ConditionalUserProperty zzaob;

    public zzhr(zzhk zzhkVar, AppMeasurement.ConditionalUserProperty conditionalUserProperty) {
        this.zzanw = zzhkVar;
        this.zzaob = conditionalUserProperty;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanw.zzb(this.zzaob);
    }
}
