package com.tencent.matrix.lifecycle.supervisor;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class h implements j {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f34253d;

    public h(IBinder iBinder) {
        this.f34253d = iBinder;
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void C3(ProcessToken processToken) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            if (processToken != null) {
                parcelObtain.writeInt(1);
                processToken.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f34253d.transact(5, parcelObtain, parcelObtain2, 0)) {
                int i16 = i.f34255d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void C9(ProcessToken processToken) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            if (processToken != null) {
                parcelObtain.writeInt(1);
                processToken.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f34253d.transact(6, parcelObtain, parcelObtain2, 0)) {
                int i16 = i.f34255d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void G2(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            parcelObtain.writeString(str);
            if (!this.f34253d.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i16 = i.f34255d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void Jd(ProcessToken processToken) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            if (processToken != null) {
                parcelObtain.writeInt(1);
                processToken.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f34253d.transact(4, parcelObtain, parcelObtain2, 0)) {
                int i16 = i.f34255d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void Je(ProcessToken processToken) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            if (processToken != null) {
                parcelObtain.writeInt(1);
                processToken.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f34253d.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i16 = i.f34255d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public String a3() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            if (!this.f34253d.transact(7, parcelObtain, parcelObtain2, 0)) {
                int i16 = i.f34255d;
            }
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f34253d;
    }

    @Override // com.tencent.matrix.lifecycle.supervisor.j
    public void v6(ProcessToken[] processTokenArr, g gVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            parcelObtain.writeTypedArray(processTokenArr, 0);
            parcelObtain.writeStrongBinder(gVar != null ? gVar.asBinder() : null);
            if (!this.f34253d.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i16 = i.f34255d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
