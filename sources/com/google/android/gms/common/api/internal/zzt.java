package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes11.dex */
final class zzt implements zzbq {
    private final /* synthetic */ zzr zzgc;

    private zzt(zzr zzrVar) {
        this.zzgc = zzrVar;
    }

    @Override // com.google.android.gms.common.api.internal.zzbq
    public final void zzb(int i16, boolean z16) {
        this.zzgc.zzga.lock();
        try {
            if (this.zzgc.zzfz || this.zzgc.zzfy == null || !this.zzgc.zzfy.isSuccess()) {
                this.zzgc.zzfz = false;
                this.zzgc.zza(i16, z16);
            } else {
                this.zzgc.zzfz = true;
                this.zzgc.zzfs.onConnectionSuspended(i16);
            }
        } finally {
            this.zzgc.zzga.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzbq
    public final void zzc(ConnectionResult connectionResult) {
        this.zzgc.zzga.lock();
        try {
            this.zzgc.zzfx = connectionResult;
            this.zzgc.zzaa();
        } finally {
            this.zzgc.zzga.unlock();
        }
    }

    public /* synthetic */ zzt(zzr zzrVar, zzs zzsVar) {
        this(zzrVar);
    }

    @Override // com.google.android.gms.common.api.internal.zzbq
    public final void zzb(Bundle bundle) {
        this.zzgc.zzga.lock();
        try {
            this.zzgc.zza(bundle);
            this.zzgc.zzfx = ConnectionResult.RESULT_SUCCESS;
            this.zzgc.zzaa();
        } finally {
            this.zzgc.zzga.unlock();
        }
    }
}
