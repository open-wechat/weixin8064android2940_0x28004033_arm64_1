package com.google.android.gms.iid;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* loaded from: classes11.dex */
public final class zzi extends Binder {
    private final zze zzbi;

    public zzi(zze zzeVar) {
        this.zzbi = zzeVar;
    }

    public final void zzd(zzg zzgVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Log.isLoggable("EnhancedIntentService", 3);
        Log.isLoggable("EnhancedIntentService", 3);
        this.zzbi.zzax.execute(new zzj(this, zzgVar));
    }
}
