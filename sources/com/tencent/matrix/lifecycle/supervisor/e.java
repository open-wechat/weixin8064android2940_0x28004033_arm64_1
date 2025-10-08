package com.tencent.matrix.lifecycle.supervisor;

import android.os.IBinder;
import android.os.Parcel;
import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public class e implements g {

    /* renamed from: d */
    public final IBinder f34249d;

    public e(IBinder iBinder) {
        this.f34249d = iBinder;
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.g
    public MemInfo N4() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            if (!this.f34249d.transact(4, parcelObtain, parcelObtain2, 0)) {
                int i16 = f.f34250d;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? MemInfo.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.g
    public void Y7(String str, String str2, int i16, boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(z16 ? 1 : 0);
            if (!this.f34249d.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i17 = f.f34250d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f34249d;
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.g
    public void o2(String str, String str2, int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeInt(i16);
            if (!this.f34249d.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i17 = f.f34250d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.g
    public void y4(String str, String str2, boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeInt(z16 ? 1 : 0);
            if (!this.f34249d.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i16 = f.f34250d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
