package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* loaded from: classes14.dex */
final class zzin implements Runnable {
    private final /* synthetic */ zzie zzaow;
    private final /* synthetic */ zzii zzape;

    public zzin(zzii zziiVar, zzie zzieVar) {
        this.zzape = zziiVar;
        this.zzaow = zzieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        String str;
        String str2;
        String packageName;
        zzey zzeyVar = this.zzape.zzaoy;
        if (zzeyVar == null) {
            this.zzape.zzge().zzim().log("Failed to send current screen to service");
            return;
        }
        try {
            zzie zzieVar = this.zzaow;
            if (zzieVar == null) {
                j16 = 0;
                str = null;
                str2 = null;
                packageName = this.zzape.getContext().getPackageName();
            } else {
                j16 = zzieVar.zzaoj;
                str = zzieVar.zzul;
                str2 = zzieVar.zzaoi;
                packageName = this.zzape.getContext().getPackageName();
            }
            zzeyVar.zza(j16, str, str2, packageName);
            this.zzape.zzcu();
        } catch (RemoteException e16) {
            this.zzape.zzge().zzim().zzg("Failed to send current screen to the service", e16);
        }
    }
}
