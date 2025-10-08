package com.tencent.mm.network;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class q extends Binder implements r {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f67983d = 0;

    public q() {
        attachInterface(this, "com.tencent.mm.network.IAccInfo_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        boolean zContains;
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.network.IAccInfo_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.network.IAccInfo_AIDL");
            return true;
        }
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        int i18 = 0;
        switch (i16) {
            case 1:
                ((AccInfo) this).reset();
                parcel2.writeNoException();
                return true;
            case 2:
                ((AccInfo) this).z(parcel.createByteArray(), parcel.createByteArray(), parcel.createByteArray(), parcel.readInt(), parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 3:
                ((AccInfo) this).a(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 4:
                ((AccInfo) this).f67773e = parcel.readString();
                parcel2.writeNoException();
                return true;
            case 5:
                ((AccInfo) this).p1(parcel.createByteArray());
                parcel2.writeNoException();
                return true;
            case 6:
                ((AccInfo) this).f67781p = parcel.createByteArray();
                parcel2.writeNoException();
                return true;
            case 7:
                String str = ((AccInfo) this).f67773e;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 8:
                byte[] bArrP = ((AccInfo) this).p(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrP);
                return true;
            case 9:
                byte[] bArr = ((AccInfo) this).f67778m;
                parcel2.writeNoException();
                parcel2.writeByteArray(bArr);
                return true;
            case 10:
                byte[] bArr2 = ((AccInfo) this).f67781p;
                parcel2.writeNoException();
                parcel2.writeByteArray(bArr2);
                return true;
            case 11:
                int i19 = ((AccInfo) this).f67779n;
                parcel2.writeNoException();
                parcel2.writeInt(i19);
                return true;
            case 12:
                boolean zIsLogin = ((AccInfo) this).isLogin();
                parcel2.writeNoException();
                parcel2.writeInt(zIsLogin ? 1 : 0);
                return true;
            case 13:
                ((AccInfo) this).Z0(parcel.readString(), parcel.createByteArray());
                parcel2.writeNoException();
                return true;
            case 14:
                byte[] bArrS = ((AccInfo) this).s(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrS);
                return true;
            case 15:
                ((AccInfo) this).x0(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 16:
                boolean z16 = ((AccInfo) this).f67782q;
                parcel2.writeNoException();
                parcel2.writeInt(z16 ? 1 : 0);
                return true;
            case 17:
                String str2 = ((AccInfo) this).f67783r;
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 18:
                ((AccInfo) this).f67783r = parcel.readString();
                parcel2.writeNoException();
                return true;
            case 19:
                ((AccInfo) this).n0(parcel.readInt() != 0 ? AccInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 20:
                ((AccInfo) this).c(parcel.readInt(), parcel.createByteArray());
                parcel2.writeNoException();
                return true;
            case 21:
                ((AccInfo) this).V0(parcel.readInt(), parcel.createByteArray(), parcel.createByteArray(), parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 22:
                byte[] bArrCreateByteArray = parcel.createByteArray();
                AccInfo accInfo = (AccInfo) this;
                synchronized (accInfo.f67789x) {
                    accInfo.f67789x.add(new String(bArrCreateByteArray));
                }
                parcel2.writeNoException();
                return true;
            case 23:
                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                AccInfo accInfo2 = (AccInfo) this;
                synchronized (accInfo2.f67789x) {
                    zContains = accInfo2.f67789x.contains(new String(bArrCreateByteArray2));
                }
                parcel2.writeNoException();
                parcel2.writeInt(zContains ? 1 : 0);
                return true;
            case 24:
                byte[] bArrV = ((AccInfo) this).V(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrV);
                return true;
            case 25:
                byte[] bArrZ0 = ((AccInfo) this).z0(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrZ0);
                return true;
            case 26:
                byte[] bArrQ0 = ((AccInfo) this).Q0(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrQ0);
                return true;
            case 27:
                boolean zT = ((AccInfo) this).t(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zT ? 1 : 0);
                return true;
            case 28:
                ((AccInfo) this).Z();
                parcel2.writeNoException();
                return true;
            case 29:
                AccInfo accInfo3 = (AccInfo) this;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "clearAxHost", null);
                accInfo3.f67785t.clear();
                accInfo3.f67791z.clear();
                parcel2.writeNoException();
                return true;
            case 30:
                String string = parcel.readString();
                AccInfo accInfo4 = (AccInfo) this;
                if (accInfo4.t(string)) {
                    byte[] bArrQ02 = accInfo4.Q0(string);
                    byte[] bArrZ02 = accInfo4.z0(string);
                    if (bArrQ02 != null && bArrQ02.length > 0 && bArrZ02 != null && bArrZ02.length > 0) {
                        i18 = 1;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(i18);
                return true;
            case 31:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "cleanMainHostAlgo", null);
                ((AccInfo) this).f67790y.clear();
                parcel2.writeNoException();
                return true;
            case 32:
                ((AccInfo) this).d(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 33:
                int I = ((AccInfo) this).I(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(I);
                return true;
            case 34:
                int iJ0 = ((AccInfo) this).J0(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iJ0);
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
