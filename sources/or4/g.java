package or4;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public abstract class g extends Binder implements h {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f321518d = 0;

    public g() {
        attachInterface(this, "com.tencent.mm.remoteservice.ICommRemoteServer");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) throws ClassNotFoundException, SecurityException {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.remoteservice.ICommRemoteServer");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.remoteservice.ICommRemoteServer");
            return true;
        }
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
        ((i) this).X3(string, string2, bundle, d.asInterface(parcel.readStrongBinder()));
        parcel2.writeNoException();
        if (bundle != null) {
            parcel2.writeInt(1);
            bundle.writeToParcel(parcel2, 1);
        } else {
            parcel2.writeInt(0);
        }
        return true;
    }
}
