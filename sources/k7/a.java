package k7;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f286702d;

    public a(IBinder iBinder) {
        this.f286702d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f286702d;
    }

    public String d(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            parcelObtain.writeString(str);
            this.f286702d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
