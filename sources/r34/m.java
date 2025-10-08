package r34;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class m extends Binder implements n {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f341801d = 0;

    public m() {
        attachInterface(this, "com.tencent.mm.plugin.talkroom.component.ITalkRoomPlayer_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) throws IllegalStateException {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.talkroom.component.ITalkRoomPlayer_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.talkroom.component.ITalkRoomPlayer_AIDL");
            return true;
        }
        if (i16 == 1) {
            ((a0) this).P0();
            parcel2.writeNoException();
        } else if (i16 == 2) {
            ((a0) this).c1();
            parcel2.writeNoException();
        } else if (i16 == 3) {
            ((a0) this).release();
            parcel2.writeNoException();
        } else if (i16 == 4) {
            int iE1 = ((a0) this).e1();
            parcel2.writeNoException();
            parcel2.writeInt(iE1);
        } else {
            if (i16 != 5) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            ((a0) this).start();
            parcel2.writeNoException();
        }
        return true;
    }
}
