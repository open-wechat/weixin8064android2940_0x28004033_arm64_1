package on1;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public class d implements f {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f321089d;

    public d(IBinder iBinder) {
        this.f321089d = iBinder;
    }

    @Override // on1.f
    public void Ad(String str, long j16, long j17) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadServiceCallback");
            parcelObtain.writeString(str);
            parcelObtain.writeLong(j16);
            parcelObtain.writeLong(j17);
            this.f321089d.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f321089d;
    }

    @Override // on1.f
    public void v2(String str, int i16, int i17, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadServiceCallback");
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeString(str2);
            this.f321089d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
