package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class z implements b0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f68047d;

    public z(IBinder iBinder) {
        this.f68047d = iBinder;
    }

    @Override // com.tencent.mm.network.b0
    public void Cd(boolean z16, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IMMNetCommonCallback_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            parcelObtain.writeInt(i16);
            this.f68047d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f68047d;
    }
}
