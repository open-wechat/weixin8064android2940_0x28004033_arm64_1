package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public class q0 implements s0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f67984d;

    public q0(IBinder iBinder) {
        this.f67984d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f67984d;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IOnNetworkChange_AIDL");
            parcelObtain.writeInt(i16);
            this.f67984d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
