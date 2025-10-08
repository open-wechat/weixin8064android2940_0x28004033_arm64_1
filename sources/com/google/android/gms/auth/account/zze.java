package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class zze extends com.google.android.gms.internal.auth.zze implements zzd {
    public zze() {
        super("com.google.android.gms.auth.account.IWorkAccountCallback");
    }

    @Override // com.google.android.gms.internal.auth.zze
    public final boolean dispatchTransaction(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1) {
            zzf((Account) com.google.android.gms.internal.auth.zzf.zzd(parcel, Account.CREATOR));
        } else {
            if (i16 != 2) {
                return false;
            }
            zzd(com.google.android.gms.internal.auth.zzf.zzd(parcel));
        }
        return true;
    }
}
