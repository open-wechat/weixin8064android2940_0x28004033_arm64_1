package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
final class zzhy implements Runnable {
    private final /* synthetic */ AtomicReference zzanv;
    private final /* synthetic */ zzhk zzanw;

    public zzhy(zzhk zzhkVar, AtomicReference atomicReference) {
        this.zzanw = zzhkVar;
        this.zzanv = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzanv) {
            try {
                AtomicReference atomicReference = this.zzanv;
                zzef zzefVarZzgg = this.zzanw.zzgg();
                atomicReference.set(Double.valueOf(zzefVarZzgg.zzc(zzefVarZzgg.zzfv().zzah(), zzew.zzaht)));
            } finally {
                this.zzanv.notify();
            }
        }
    }
}
