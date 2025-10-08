package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* loaded from: classes14.dex */
final class zzip implements Runnable {
    private final /* synthetic */ zzdz zzane;
    private final /* synthetic */ zzii zzape;

    public zzip(zzii zziiVar, zzdz zzdzVar) {
        this.zzape = zziiVar;
        this.zzane = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzey zzeyVar = this.zzape.zzaoy;
        if (zzeyVar == null) {
            this.zzape.zzge().zzim().log("Failed to send measurementEnabled to service");
            return;
        }
        try {
            zzeyVar.zzb(this.zzane);
            this.zzape.zzcu();
        } catch (RemoteException e16) {
            this.zzape.zzge().zzim().zzg("Failed to send measurementEnabled to the service", e16);
        }
    }
}
