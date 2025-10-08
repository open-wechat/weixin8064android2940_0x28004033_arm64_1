package te5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class a extends Binder implements IInterface {
    public a() {
        attachInterface(this, "com.tencent.tinker.lib.IForeService");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1) {
            parcel.enforceInterface("com.tencent.tinker.lib.IForeService");
            parcel2.writeNoException();
            return true;
        }
        if (i16 != 1598968902) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        parcel2.writeString("com.tencent.tinker.lib.IForeService");
        return true;
    }
}
