package com.tencent.mm.network;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class j0 extends Binder implements k0 {
    public j0() {
        attachInterface(this, "com.tencent.mm.network.IOnAutoAuth_AIDL");
    }

    public static k0 c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.network.IOnAutoAuth_AIDL");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof k0)) ? new i0(iBinder) : (k0) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.IOnAutoAuth_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.IOnAutoAuth_AIDL");
            return true;
        }
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        Jg(w0.c(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readString());
        parcel2.writeNoException();
        return true;
    }
}
