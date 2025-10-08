package com.tencent.mm.network;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public abstract class n0 extends Binder implements o0 {
    public n0() {
        attachInterface(this, "com.tencent.mm.network.IOnGYNetEnd_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.IOnGYNetEnd_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.IOnGYNetEnd_AIDL");
            return true;
        }
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        F3(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), w0.c(parcel.readStrongBinder()), parcel.createByteArray(), parcel.readInt(), parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
