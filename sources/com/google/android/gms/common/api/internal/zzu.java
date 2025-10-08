package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes11.dex */
final class zzu implements zzbq {
    private final /* synthetic */ zzr zzgc;

    private zzu(zzr zzrVar) {
        this.zzgc = zzrVar;
    }

    @Override // com.google.android.gms.common.api.internal.zzbq
    public final void zzb(int i16, boolean z16) {
        this.zzgc.zzga.lock();
        try {
            if (this.zzgc.zzfz) {
                this.zzgc.zzfz = false;
                this.zzgc.zza(i16, z16);
            } else {
                this.zzgc.zzfz = true;
                this.zzgc.zzfr.onConnectionSuspended(i16);
            }
        } finally {
            this.zzgc.zzga.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzbq
    public final void zzc(ConnectionResult connectionResult) {
        this.zzgc.zzga.lock();
        try {
            this.zzgc.zzfy = connectionResult;
            this.zzgc.zzaa();
        } finally {
            this.zzgc.zzga.unlock();
        }
    }

    public /* synthetic */ zzu(zzr zzrVar, zzs zzsVar) {
        this(zzrVar);
    }

    @Override // com.google.android.gms.common.api.internal.zzbq
    public final void zzb(Bundle bundle) {
        this.zzgc.zzga.lock();
        try {
            this.zzgc.zzfy = ConnectionResult.RESULT_SUCCESS;
            this.zzgc.zzaa();
        } finally {
            this.zzgc.zzga.unlock();
        }
    }
}
