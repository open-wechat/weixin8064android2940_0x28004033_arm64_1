package com.tencent.mm.network;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes9.dex */
public abstract class r0 extends Binder implements s0 {
    static final int TRANSACTION_onNetworkChange = 1;

    public r0() {
        attachInterface(this, "com.tencent.mm.network.IOnNetworkChange_AIDL");
    }

    public static s0 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.network.IOnNetworkChange_AIDL");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof s0)) ? new q0(iBinder) : (s0) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.IOnNetworkChange_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.IOnNetworkChange_AIDL");
            return true;
        }
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        onNetworkChange(parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
