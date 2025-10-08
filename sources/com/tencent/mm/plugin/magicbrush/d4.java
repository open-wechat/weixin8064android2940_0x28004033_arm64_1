package com.tencent.mm.plugin.magicbrush;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.Surface;

/* loaded from: classes8.dex */
public abstract class d4 extends Binder implements e4 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f139192d = 0;

    public d4() {
        attachInterface(this, "com.tencent.mm.plugin.magicbrush.IMBServerMgr");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.magicbrush.IMBServerMgr");
            return true;
        }
        u3 s3Var = null;
        switch (i16) {
            case 1:
                ((n23.t) this).N7(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 2:
                ((n23.t) this).e7(parcel.readString(), parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 3:
                ((n23.t) this).w6(parcel.readString(), parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 4:
                ((n23.t) this).k3(parcel.readString(), parcel.readInt(), (Surface) (parcel.readInt() != 0 ? Surface.CREATOR.createFromParcel(parcel) : null), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 5:
                ((n23.t) this).u7(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 6:
                ((n23.t) this).lh(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 7:
                ((n23.t) this).le(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.createIntArray(), parcel.createFloatArray(), parcel.createFloatArray());
                parcel2.writeNoException();
                return true;
            case 8:
                ((n23.t) this).P3(parcel.readString(), parcel.readInt() != 0 ? MBBuildConfig.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 9:
                ((n23.t) this).G3(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 10:
                ((n23.t) this).se(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                ((n23.t) this).Zd(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 12:
                ((n23.t) this).ef(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 13:
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.magicbrush.IMBClientMgr");
                    s3Var = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof u3)) ? new s3(strongBinder) : (u3) iInterfaceQueryLocalInterface;
                }
                ((n23.t) this).Oe(string, s3Var);
                parcel2.writeNoException();
                return true;
            case 14:
                ((n23.t) this).D6(parcel.readString(), parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 15:
                String strK7 = ((n23.t) this).K7();
                parcel2.writeNoException();
                parcel2.writeString(strK7);
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
