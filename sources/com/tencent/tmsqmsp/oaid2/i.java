package com.tencent.tmsqmsp.oaid2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes8.dex */
public interface i extends IInterface {

    public static abstract class a extends Binder implements i {
        public a() {
            attachInterface(this, "com.hihonor.cloudservice.oaid.IOAIDCallBack");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
            if (i16 == 1) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                if (parcel2 != null) {
                    parcel2.writeNoException();
                }
                return true;
            }
            if (i16 == 2) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                if (parcel2 != null) {
                    parcel2.writeNoException();
                }
                return true;
            }
            if (i16 == 1598968902) {
                parcel.enforceInterface("com.hihonor.cloudservice.oaid.IOAIDCallBack");
                return true;
            }
            try {
                return super.onTransact(i16, parcel, parcel2, i17);
            } catch (RemoteException e16) {
                t0.a("honor onTransact exception." + e16.toString());
                return false;
            }
        }
    }

    void a(int i16, long j16, boolean z16, float f16, double d16, String str);

    void a(int i16, Bundle bundle);
}
