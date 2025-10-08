package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public class m0 implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f67941d;

    public m0(IBinder iBinder) {
        this.f67941d = iBinder;
    }

    @Override // com.tencent.mm.network.o0
    public void F3(int i16, int i17, int i18, String str, z0 z0Var, byte[] bArr, int i19, int i26) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.IOnGYNetEnd_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(z0Var);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeInt(i19);
            parcelObtain.writeInt(i26);
            this.f67941d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f67941d;
    }
}
