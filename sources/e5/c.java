package e5;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class c implements d {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f218578d;

    public c(IBinder iBinder) {
        this.f218578d = iBinder;
    }

    @Override // e5.d
    public void U1(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
            parcelObtain.writeStringArray(strArr);
            this.f218578d.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f218578d;
    }
}
