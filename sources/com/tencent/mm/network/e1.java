package com.tencent.mm.network;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public abstract class e1 extends Binder implements f1 {
    public e1() {
        attachInterface(this, "com.tencent.mm.network.IWorkerCallback_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.IWorkerCallback_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.IWorkerCallback_AIDL");
            return true;
        }
        if (i16 == 1) {
            parcel2.writeNoException();
            parcel2.writeInt(1);
        } else {
            if (i16 != 2) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            ((com.tencent.mm.app.f0) this).h8(parcel.readInt() != 0 ? AccInfo.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
        }
        return true;
    }
}
