package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;

/* loaded from: classes11.dex */
final class zzk implements zzm<Bundle> {
    private final /* synthetic */ Account zzr;

    public zzk(Account account) {
        this.zzr = account;
    }

    @Override // com.google.android.gms.auth.zzm
    public final /* synthetic */ Bundle zze(IBinder iBinder) {
        return (Bundle) zzg.zzd(com.google.android.gms.internal.auth.zzi.zzd(iBinder).zzd(this.zzr));
    }
}
