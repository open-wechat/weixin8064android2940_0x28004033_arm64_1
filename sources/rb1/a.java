package rb1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f343926d;

    public a(IBinder iBinder) {
        this.f343926d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f343926d;
    }

    @Override // rb1.c
    public int x3(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.appbrand.preloading.IAppBrandProgressTriggerCall");
            parcelObtain.writeInt(i16);
            this.f343926d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
