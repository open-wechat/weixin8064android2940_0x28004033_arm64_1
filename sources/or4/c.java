package or4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class c implements e {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f321516d;

    public c(IBinder iBinder) {
        this.f321516d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f321516d;
    }

    @Override // or4.e
    public void onCallback(String str, Bundle bundle, boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.remoteservice.ICommClientCallback");
            parcelObtain.writeString(str);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f321516d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                bundle.readFromParcel(parcelObtain2);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
