package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class c0 implements e0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f67844d;

    public c0(IBinder iBinder) {
        this.f67844d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f67844d;
    }

    @Override // com.tencent.mm.network.e0
    public void networkAnalysisCallBack(int i16, int i17, boolean z16, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.INetworkDiagnoseCallback_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(z16 ? 1 : 0);
            parcelObtain.writeString(str);
            this.f67844d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
