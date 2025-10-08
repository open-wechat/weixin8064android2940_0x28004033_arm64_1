package cx0;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.tencent.mm.modelstat.w;
import com.tencent.mm.modelstat.z;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class b extends Binder implements c {
    public b() {
        attachInterface(this, "com.tencent.mm.network.connpool.IConnPoolMoniter_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.connpool.IConnPoolMoniter_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.connpool.IConnPoolMoniter_AIDL");
            return true;
        }
        if (i16 == 1) {
            j1.e().k(new z((w) this, parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0), 3000L);
            parcel2.writeNoException();
        } else {
            if (i16 != 2) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            ((w) this).Kg(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            parcel2.writeNoException();
        }
        return true;
    }
}
