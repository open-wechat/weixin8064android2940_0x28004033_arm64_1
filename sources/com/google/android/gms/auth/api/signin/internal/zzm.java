package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.api.Status;

/* loaded from: classes11.dex */
final class zzm extends zzd {
    private final /* synthetic */ zzl zzey;

    public zzm(zzl zzlVar) {
        this.zzey = zzlVar;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zzd, com.google.android.gms.auth.api.signin.internal.zzt
    public final void zzg(Status status) {
        this.zzey.setResult((zzl) status);
    }
}
