package com.tencent.tmsqmsp.oaid2;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes8.dex */
public final class y1 implements y {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f202301d;

    public y1(IBinder iBinder) {
        this.f202301d = iBinder;
    }

    @Override // com.tencent.tmsqmsp.oaid2.y
    public final String a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            this.f202301d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (RemoteException unused) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return "";
        } catch (Throwable th6) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th6;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f202301d;
    }

    @Override // com.tencent.tmsqmsp.oaid2.y
    public final boolean c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        boolean z16 = false;
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            this.f202301d.transact(2, parcelObtain, parcelObtain2, 0);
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

    @Override // com.tencent.tmsqmsp.oaid2.y
    public final String d() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            this.f202301d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (RemoteException unused) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return "";
        } catch (Throwable th6) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th6;
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.y
    public final void f() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            this.f202301d.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (RemoteException unused) {
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.y
    public final boolean g() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        boolean z16 = false;
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            this.f202301d.transact(1, parcelObtain, parcelObtain2, 0);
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
