package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;

/* loaded from: classes11.dex */
final class zzaq extends zzam {
    private final /* synthetic */ zzap zzds;

    public zzaq(zzap zzapVar) {
        this.zzds = zzapVar;
    }

    @Override // com.google.android.gms.internal.auth.zzam, com.google.android.gms.internal.auth.zzba
    public final void zzd(Status status, Credential credential) {
        this.zzds.setResult((zzap) new zzan(status, credential));
    }

    @Override // com.google.android.gms.internal.auth.zzam, com.google.android.gms.internal.auth.zzba
    public final void zze(Status status) {
        this.zzds.setResult((zzap) zzan.zzf(status));
    }
}
