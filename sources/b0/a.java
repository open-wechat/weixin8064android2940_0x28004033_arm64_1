package b0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f10507d;

    public a(IBinder iBinder) {
        this.f10507d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f10507d;
    }

    @Override // b0.c
    public void q5(int i16, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(c.f10509e0);
            parcelObtain.writeInt(i16);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f10507d.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
