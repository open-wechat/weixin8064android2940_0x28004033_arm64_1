package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class i0 implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f67907d;

    public i0(IBinder iBinder) {
        this.f67907d = iBinder;
    }

    @Override // com.tencent.mm.network.k0
    public void Jg(z0 z0Var, int i16, int i17, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IOnAutoAuth_AIDL");
            parcelObtain.writeStrongInterface(z0Var);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeString(str);
            this.f67907d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f67907d;
    }
}
