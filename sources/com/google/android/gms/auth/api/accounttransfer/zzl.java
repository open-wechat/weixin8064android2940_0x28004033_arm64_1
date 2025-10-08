package com.google.android.gms.auth.api.accounttransfer;

import com.google.android.gms.auth.api.accounttransfer.AccountTransferClient;
import com.google.android.gms.internal.auth.zzac;
import com.google.android.gms.internal.auth.zzak;

/* loaded from: classes11.dex */
final class zzl extends AccountTransferClient.zzf {
    private final /* synthetic */ zzak zzbe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzl(AccountTransferClient accountTransferClient, zzak zzakVar) {
        super(null);
        this.zzbe = zzakVar;
    }

    @Override // com.google.android.gms.auth.api.accounttransfer.AccountTransferClient.zze
    public final void zzd(zzac zzacVar) {
        zzacVar.zzd(this.zzbi, this.zzbe);
    }
}
