package or4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class f implements h {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f321517d;

    public f(IBinder iBinder) {
        this.f321517d = iBinder;
    }

    @Override // or4.h
    public void X3(String str, String str2, Bundle bundle, e eVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.remoteservice.ICommRemoteServer");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeStrongInterface(eVar);
            this.f321517d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                bundle.readFromParcel(parcelObtain2);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f321517d;
    }
}
