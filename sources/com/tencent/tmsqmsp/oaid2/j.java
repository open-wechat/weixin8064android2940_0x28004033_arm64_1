package com.tencent.tmsqmsp.oaid2;

import android.os.IBinder;
import android.os.Parcel;
import com.tencent.tmsqmsp.oaid2.i;

/* loaded from: classes8.dex */
public class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f202211a;

    public j(IBinder iBinder) {
        this.f202211a = iBinder;
    }

    @Override // com.tencent.tmsqmsp.oaid2.k
    public void a(i iVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
            parcelObtain.writeStrongBinder(iVar != null ? (i.a) iVar : null);
            this.f202211a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (Exception unused) {
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f202211a;
    }

    @Override // com.tencent.tmsqmsp.oaid2.k
    public void b(i iVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
            parcelObtain.writeStrongBinder(iVar != null ? (i.a) iVar : null);
            this.f202211a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (Exception unused) {
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
