package cx0;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes10.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f206671d;

    public a(IBinder iBinder) {
        this.f206671d = iBinder;
    }

    @Override // cx0.c
    public void Kg(int i16, int i17, int i18, int i19) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.network.connpool.IConnPoolMoniter_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(i18);
            parcelObtain.writeInt(i19);
            this.f206671d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f206671d;
    }
}
