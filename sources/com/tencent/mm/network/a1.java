package com.tencent.mm.network;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class a1 implements c1 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f67836d;

    public a1(IBinder iBinder) {
        this.f67836d = iBinder;
    }

    @Override // com.tencent.mm.network.c1
    public void Nc(boolean z16, float f16, float f17, boolean z17, int i16, int i17, int i18) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.ISpeedTestCallback_AIDL");
            parcelObtain.writeInt(z16 ? 1 : 0);
            parcelObtain.writeFloat(f16);
            parcelObtain.writeFloat(f17);
            parcelObtain.writeInt(z17 ? 1 : 0);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            this.f67836d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.mm.network.c1
    public void R9(boolean z16, float f16, float f17, boolean z17, int i16, int i17, int i18, boolean z18, int i19, int i26, int i27) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.ISpeedTestCallback_AIDL");
            int i28 = 1;
            parcelObtain.writeInt(z16 ? 1 : 0);
            parcelObtain.writeFloat(f16);
            parcelObtain.writeFloat(f17);
            parcelObtain.writeInt(z17 ? 1 : 0);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            if (!z18) {
                i28 = 0;
            }
            parcelObtain.writeInt(i28);
            parcelObtain.writeInt(i19);
            parcelObtain.writeInt(i26);
            parcelObtain.writeInt(i27);
            this.f67836d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f67836d;
    }
}
