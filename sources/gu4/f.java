package gu4;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class f implements h {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f256186d;

    public f(IBinder iBinder) {
        this.f256186d = iBinder;
    }

    @Override // gu4.h
    public void Jb(IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.service.IMMServiceConnectionStub_AIDL");
            parcelObtain.writeStrongBinder(iBinder);
            this.f256186d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f256186d;
    }
}
