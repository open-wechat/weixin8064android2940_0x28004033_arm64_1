package gu4;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class i implements l {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f256197d;

    public i(IBinder iBinder) {
        this.f256197d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f256197d;
    }

    @Override // gu4.l
    public void fa(Intent intent) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.service.IMMServiceStub_AIDL");
            k.b(parcelObtain, intent, 0);
            this.f256197d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // gu4.l
    public void qc(Intent intent, h hVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.service.IMMServiceStub_AIDL");
            k.b(parcelObtain, intent, 0);
            parcelObtain.writeStrongInterface(hVar);
            this.f256197d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // gu4.l
    public void startService(Intent intent) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.service.IMMServiceStub_AIDL");
            k.b(parcelObtain, intent, 0);
            this.f256197d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // gu4.l
    public void stopService(Intent intent) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.service.IMMServiceStub_AIDL");
            k.b(parcelObtain, intent, 0);
            this.f256197d.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
