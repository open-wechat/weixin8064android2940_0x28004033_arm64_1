package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class zzs extends com.google.android.gms.internal.auth.zze implements zzr {
    public zzs() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // com.google.android.gms.internal.auth.zze
    public final boolean dispatchTransaction(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1) {
            zzq();
        } else {
            if (i16 != 2) {
                return false;
            }
            zzr();
        }
        return true;
    }
}
