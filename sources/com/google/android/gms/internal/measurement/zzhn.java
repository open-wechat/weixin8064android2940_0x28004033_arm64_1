package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
final class zzhn implements Runnable {
    private final /* synthetic */ AtomicReference zzanv;
    private final /* synthetic */ zzhk zzanw;
    private final /* synthetic */ boolean zzanz;

    public zzhn(zzhk zzhkVar, AtomicReference atomicReference, boolean z16) {
        this.zzanw = zzhkVar;
        this.zzanv = atomicReference;
        this.zzanz = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzanw.zzfx().zza(this.zzanv, this.zzanz);
    }
}
