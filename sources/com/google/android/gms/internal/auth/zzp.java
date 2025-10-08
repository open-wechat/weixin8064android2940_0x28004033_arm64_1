package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* loaded from: classes11.dex */
final class zzp extends zzq {
    private final /* synthetic */ zzo zzai;

    public zzp(zzo zzoVar) {
        this.zzai = zzoVar;
    }

    @Override // com.google.android.gms.internal.auth.zzq, com.google.android.gms.auth.account.zzd
    public final void zzd(boolean z16) {
        this.zzai.setResult((zzo) new zzt(z16 ? Status.RESULT_SUCCESS : zzk.zzaf));
    }
}
