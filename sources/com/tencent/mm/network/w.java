package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class w implements y {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f68030d;

    public w(IBinder iBinder) {
        this.f68030d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f68030d;
    }

    @Override // com.tencent.mm.network.y
    public void h7(int i16, int i17, long j16, long j17) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IIpxxCallback_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeLong(j16);
            parcelObtain.writeLong(j17);
            this.f68030d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
