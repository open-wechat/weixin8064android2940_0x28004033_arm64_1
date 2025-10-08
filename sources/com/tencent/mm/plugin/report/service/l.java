package com.tencent.mm.plugin.report.service;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class l implements n {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f148954d;

    public l(IBinder iBinder) {
        this.f148954d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f148954d;
    }

    @Override // com.tencent.mm.plugin.report.service.n
    public void r3(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.report.service.IKVReport_AIDL");
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f148954d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                bundle.readFromParcel(parcelObtain2);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
