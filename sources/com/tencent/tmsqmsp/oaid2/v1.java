package com.tencent.tmsqmsp.oaid2;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public final class v1 implements u {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f202286d;

    public v1(IBinder iBinder) {
        this.f202286d = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f202286d;
    }

    @Override // com.tencent.tmsqmsp.oaid2.u
    public final boolean h() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            this.f202286d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.u
    public final String m() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            this.f202286d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
