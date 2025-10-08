package gu4;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class j extends Binder implements l {
    public j() {
        attachInterface(this, "com.tencent.mm.service.IMMServiceStub_AIDL");
    }

    public static l c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.service.IMMServiceStub_AIDL");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof l)) ? new i(iBinder) : (l) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        h fVar;
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.service.IMMServiceStub_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.service.IMMServiceStub_AIDL");
            return true;
        }
        if (i16 == 1) {
            Intent intent = (Intent) k.a(parcel, Intent.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                fVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.service.IMMServiceConnectionStub_AIDL");
                fVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h)) ? new f(strongBinder) : (h) iInterfaceQueryLocalInterface;
            }
            ((a) this).qc(intent, fVar);
            parcel2.writeNoException();
        } else if (i16 == 2) {
            ((a) this).fa((Intent) k.a(parcel, Intent.CREATOR));
            parcel2.writeNoException();
        } else if (i16 == 3) {
            ((a) this).startService((Intent) k.a(parcel, Intent.CREATOR));
            parcel2.writeNoException();
        } else {
            if (i16 != 4) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            ((a) this).stopService((Intent) k.a(parcel, Intent.CREATOR));
            parcel2.writeNoException();
        }
        return true;
    }
}
