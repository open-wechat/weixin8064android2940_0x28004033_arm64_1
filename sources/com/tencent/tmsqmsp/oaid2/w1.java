package com.tencent.tmsqmsp.oaid2;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes8.dex */
public final class w1 implements v {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f202294d;

    public w1(IBinder iBinder) {
        this.f202294d = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f202294d;
    }

    @Override // com.tencent.tmsqmsp.oaid2.v
    public final String b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
            this.f202294d.transact(1, parcelObtain, parcelObtain2, 0);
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

    @Override // com.tencent.tmsqmsp.oaid2.v
    public final String c(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
            parcelObtain.writeString(str);
            this.f202294d.transact(5, parcelObtain, parcelObtain2, 0);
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

    @Override // com.tencent.tmsqmsp.oaid2.v
    public final boolean c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        boolean z16 = false;
        try {
            parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
            this.f202294d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                z16 = true;
            }
        } catch (RemoteException unused) {
        } catch (Throwable th6) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th6;
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
        return z16;
    }
}
