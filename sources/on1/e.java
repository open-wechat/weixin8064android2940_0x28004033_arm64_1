package on1;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public abstract class e extends Binder implements f {
    public e() {
        attachInterface(this, "com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadServiceCallback");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadServiceCallback");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadServiceCallback");
            return true;
        }
        if (i16 == 1) {
            ((rn1.d) this).v2(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
            parcel2.writeNoException();
        } else {
            if (i16 != 2) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            ((rn1.d) this).Ad(parcel.readString(), parcel.readLong(), parcel.readLong());
            parcel2.writeNoException();
        }
        return true;
    }
}
