package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public class f0 implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f67848d;

    public f0(IBinder iBinder) {
        this.f67848d = iBinder;
    }

    @Override // com.tencent.mm.network.h0
    public boolean G4(s0 s0Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.INetworkEvent_AIDL");
            parcelObtain.writeStrongInterface(s0Var);
            this.f67848d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f67848d;
    }

    @Override // com.tencent.mm.network.h0
    public int sg() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.INetworkEvent_AIDL");
            this.f67848d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
