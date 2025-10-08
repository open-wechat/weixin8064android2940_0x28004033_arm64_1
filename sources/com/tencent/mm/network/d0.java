package com.tencent.mm.network;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public abstract class d0 extends Binder implements e0 {
    public d0() {
        attachInterface(this, "com.tencent.mm.network.INetworkDiagnoseCallback_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.INetworkDiagnoseCallback_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.INetworkDiagnoseCallback_AIDL");
            return true;
        }
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        ((rg0.q) this).networkAnalysisCallBack(parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readString());
        parcel2.writeNoException();
        return true;
    }
}
