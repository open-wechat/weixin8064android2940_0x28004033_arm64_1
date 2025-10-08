package r34;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class j extends Binder implements k {

    /* renamed from: d */
    public static final /* synthetic */ int f341799d = 0;

    public j() {
        attachInterface(this, "com.tencent.mm.plugin.talkroom.component.IMicRecoder_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.talkroom.component.IMicRecoder_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.talkroom.component.IMicRecoder_AIDL");
            return true;
        }
        if (i16 == 1) {
            ((p) this).Fd();
            parcel2.writeNoException();
        } else if (i16 == 2) {
            ((p) this).rd();
            parcel2.writeNoException();
        } else if (i16 == 3) {
            ((p) this).Fd();
            parcel2.writeNoException();
        } else if (i16 == 4) {
            int iE1 = ((p) this).e1();
            parcel2.writeNoException();
            parcel2.writeInt(iE1);
        } else {
            if (i16 != 5) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            parcel2.writeNoException();
        }
        return true;
    }

    @Override // r34.k
    public void release() {
        Fd();
    }
}
