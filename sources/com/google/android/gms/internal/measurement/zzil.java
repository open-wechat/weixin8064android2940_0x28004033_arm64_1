package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
final class zzil implements Runnable {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzii zzape;
    private final /* synthetic */ AtomicReference zzapf;

    public zzil(zzii zziiVar, AtomicReference atomicReference, zzdz zzdzVar) {
        this.zzape = zziiVar;
        this.zzapf = atomicReference;
        this.zzane = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzey zzeyVar;
        synchronized (this.zzapf) {
            try {
                try {
                    zzeyVar = this.zzape.zzaoy;
                } catch (RemoteException e16) {
                    this.zzape.zzge().zzim().zzg("Failed to get app instance id", e16);
                    atomicReference = this.zzapf;
                }
                if (zzeyVar == null) {
                    this.zzape.zzge().zzim().log("Failed to get app instance id");
                    return;
                }
                this.zzapf.set(zzeyVar.zzc(this.zzane));
                String str = (String) this.zzapf.get();
                if (str != null) {
                    this.zzape.zzfu().zzbr(str);
                    this.zzape.zzgf().zzakb.zzbs(str);
                }
                this.zzape.zzcu();
                atomicReference = this.zzapf;
                atomicReference.notify();
            } finally {
                this.zzapf.notify();
            }
        }
    }
}
