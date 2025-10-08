package cb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class d implements f {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f21484d;

    public d(IBinder iBinder) {
        this.f21484d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f21484d;
    }

    public Bundle e() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService");
            this.f21484d.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return (Bundle) (parcelObtain2.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcelObtain2) : null);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public int g(c cVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService");
            parcelObtain.writeStrongInterface(cVar);
            this.f21484d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
