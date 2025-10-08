package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
final class zzhp implements Runnable {
    private final /* synthetic */ AtomicReference zzanv;
    private final /* synthetic */ zzhk zzanw;

    public zzhp(zzhk zzhkVar, AtomicReference atomicReference) {
        this.zzanw = zzhkVar;
        this.zzanv = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanw.zzfx().zza(this.zzanv);
    }
}
