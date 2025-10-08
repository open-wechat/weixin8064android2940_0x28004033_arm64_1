package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
final class zzhl implements Runnable {
    private final /* synthetic */ AtomicReference zzanv;
    private final /* synthetic */ zzhk zzanw;

    public zzhl(zzhk zzhkVar, AtomicReference atomicReference) {
        this.zzanw = zzhkVar;
        this.zzanv = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzanv) {
            try {
                this.zzanv.set(Boolean.valueOf(this.zzanw.zzgg().zzhl()));
            } finally {
                this.zzanv.notify();
            }
        }
    }
}
