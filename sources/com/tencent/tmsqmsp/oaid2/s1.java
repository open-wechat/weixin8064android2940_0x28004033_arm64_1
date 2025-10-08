package com.tencent.tmsqmsp.oaid2;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes8.dex */
public final class s1 implements q0 {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f202275d;

    public s1(IBinder iBinder) {
        this.f202275d = iBinder;
    }

    @Override // com.tencent.tmsqmsp.oaid2.q0
    public final String a(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
            parcelObtain.writeString(str);
            this.f202275d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (RemoteException unused) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return null;
        } catch (Throwable th6) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th6;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f202275d;
    }

    @Override // com.tencent.tmsqmsp.oaid2.q0
    public final String a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
            this.f202275d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (RemoteException unused) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return null;
        } catch (Throwable th6) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th6;
        }
    }
}
