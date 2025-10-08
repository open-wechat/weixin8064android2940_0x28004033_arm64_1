package com.tencent.mm.plugin.magicbrush;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public abstract class t3 extends Binder implements u3 {
    public t3() {
        attachInterface(this, "com.tencent.mm.plugin.magicbrush.IMBClientMgr");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
            return true;
        }
        switch (i16) {
            case 1:
                ((n23.k) this).w8(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 2:
                ((n23.k) this).Af(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 3:
                ((n23.k) this).x8(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 4:
                ((n23.k) this).e9(parcel.readString(), parcel.readInt(), parcel.createFloatArray(), parcel.createFloatArray(), parcel.createFloatArray(), parcel.createFloatArray());
                parcel2.writeNoException();
                return true;
            case 5:
                ((n23.k) this).A7(parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 6:
                ((n23.k) this).X4(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 7:
                ((n23.k) this).aa(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 8:
                ((n23.k) this).l(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 9:
                String strY8 = ((n23.k) this).Y8(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strY8);
                return true;
            case 10:
                ((n23.k) this).ya(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 11:
                ((n23.k) this).y8(parcel.readString(), parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 12:
                ((n23.k) this).yg(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 13:
                ((n23.k) this).Rb(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 14:
                ((n23.k) this).ge(parcel.readString(), parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
