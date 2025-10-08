package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;

/* loaded from: classes11.dex */
final class zzau extends zzam {
    private BaseImplementation.ResultHolder<Status> zzdu;

    public zzau(BaseImplementation.ResultHolder<Status> resultHolder) {
        this.zzdu = resultHolder;
    }

    @Override // com.google.android.gms.internal.auth.zzam, com.google.android.gms.internal.auth.zzba
    public final void zze(Status status) {
        this.zzdu.setResult(status);
    }
}
