package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public final class zzbr extends zzej {
    private final Object lock = new Object();
    private zzav zzcw;
    private zzbs zzda;

    @Override // com.google.android.gms.wearable.internal.zzei
    public final void zza(int i16, int i17) {
        zzbs zzbsVar;
        zzav zzavVar;
        synchronized (this.lock) {
            zzbsVar = this.zzda;
            zzavVar = new zzav(i16, i17);
            this.zzcw = zzavVar;
        }
        if (zzbsVar != null) {
            zzbsVar.zzb(zzavVar);
        }
    }

    public final void zza(zzbs zzbsVar) {
        zzav zzavVar;
        synchronized (this.lock) {
            this.zzda = (zzbs) Preconditions.checkNotNull(zzbsVar);
            zzavVar = this.zzcw;
        }
        if (zzavVar != null) {
            zzbsVar.zzb(zzavVar);
        }
    }
}
