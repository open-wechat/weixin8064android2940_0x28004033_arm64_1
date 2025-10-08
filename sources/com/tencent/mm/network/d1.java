package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public class d1 implements f1 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f67847d;

    public d1(IBinder iBinder) {
        this.f67847d = iBinder;
    }

    @Override // com.tencent.mm.network.f1
    public boolean G0() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IWorkerCallback_AIDL");
            this.f67847d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f67847d;
    }

    @Override // com.tencent.mm.network.f1
    public void h8(AccInfo accInfo) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IWorkerCallback_AIDL");
            if (accInfo != null) {
                parcelObtain.writeInt(1);
                accInfo.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f67847d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
