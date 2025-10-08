package com.tencent.mm.plugin.webview.stub;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public class c implements e {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f173470d;

    public c(IBinder iBinder) {
        this.f173470d = iBinder;
    }

    @Override // com.tencent.mm.plugin.webview.stub.e
    public boolean X1() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.webview.stub.FavUrl_Result_AIDL");
            this.f173470d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f173470d;
    }

    @Override // com.tencent.mm.plugin.webview.stub.e
    public int getRet() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.webview.stub.FavUrl_Result_AIDL");
            this.f173470d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
