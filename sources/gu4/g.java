package gu4;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class g extends Binder implements h {
    public g() {
        attachInterface(this, "com.tencent.mm.service.IMMServiceConnectionStub_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.service.IMMServiceConnectionStub_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.service.IMMServiceConnectionStub_AIDL");
            return true;
        }
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        Jb(parcel.readStrongBinder());
        parcel2.writeNoException();
        return true;
    }
}
