package bb;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public abstract class f extends Binder implements g {
    public f() {
        attachInterface(this, "com.huawei.securitymgr.IAuthenticationClient");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 != 1) {
            if (i16 != 1598968902) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            parcel2.writeString("com.huawei.securitymgr.IAuthenticationClient");
            return true;
        }
        parcel.enforceInterface("com.huawei.securitymgr.IAuthenticationClient");
        int i18 = parcel.readInt();
        int i19 = parcel.readInt();
        int i26 = parcel.readInt();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        c cVar = ((b) this).f13957d.f13961c;
        cVar.sendMessage(cVar.obtainMessage(i18, i19, i26, bArrCreateByteArray));
        parcel2.writeNoException();
        return true;
    }
}
