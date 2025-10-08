package tc5;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes8.dex */
public abstract class h extends Binder implements IInterface {
    public h() {
        attachInterface(this, "com.hihonor.cloudservice.oaid.IOAIDCallBack");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        try {
            if (i16 == 1) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                parcel2.writeNoException();
                return true;
            }
            if (i16 != 2) {
                if (i16 != 1598968902) {
                    return super.onTransact(i16, parcel, parcel2, i17);
                }
                parcel2.writeString("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                return true;
            }
            parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
            int i18 = parcel.readInt();
            Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
            f fVar = ((e) this).f363611d;
            if (i18 == 0 && bundle != null) {
                fVar.f363612d = bundle.getString("oa_id_flag");
            }
            fVar.f363615g.countDown();
            parcel2.writeNoException();
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }
}
