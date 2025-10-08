package com.google.android.gms.internal.stable;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class zzb extends Binder implements IInterface {
    private static zzd zzc;

    public zzb(String str) {
        attachInterface(this, str);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public boolean dispatchTransaction(int i16, Parcel parcel, Parcel parcel2, int i17) {
        return false;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (routeToSuperOrEnforceInterface(i16, parcel, parcel2, i17)) {
            return true;
        }
        return dispatchTransaction(i16, parcel, parcel2, i17);
    }

    public boolean routeToSuperOrEnforceInterface(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 > 16777215) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        parcel.enforceInterface(getInterfaceDescriptor());
        return false;
    }
}
