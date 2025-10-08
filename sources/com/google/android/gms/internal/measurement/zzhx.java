package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
final class zzhx implements Runnable {
    private final /* synthetic */ AtomicReference zzanv;
    private final /* synthetic */ zzhk zzanw;

    public zzhx(zzhk zzhkVar, AtomicReference atomicReference) {
        this.zzanw = zzhkVar;
        this.zzanv = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzanv) {
            try {
                AtomicReference atomicReference = this.zzanv;
                zzef zzefVarZzgg = this.zzanw.zzgg();
                atomicReference.set(Integer.valueOf(zzefVarZzgg.zzb(zzefVarZzgg.zzfv().zzah(), zzew.zzahs)));
            } finally {
                this.zzanv.notify();
            }
        }
    }
}
