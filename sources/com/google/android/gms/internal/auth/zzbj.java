package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* loaded from: classes11.dex */
public abstract class zzbj extends zze implements zzbi {
    public zzbj() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zze
    public final boolean dispatchTransaction(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1) {
            zzd((ProxyResponse) zzf.zzd(parcel, ProxyResponse.CREATOR));
        } else {
            if (i16 != 2) {
                return false;
            }
            zzf(parcel.readString());
        }
        parcel2.writeNoException();
        return true;
    }
}
