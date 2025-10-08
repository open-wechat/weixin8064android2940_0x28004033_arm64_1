package r34;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class f implements h {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f341797d;

    public f(IBinder iBinder) {
        this.f341797d = iBinder;
    }

    @Override // r34.h
    public void R3(int i16, int i17, boolean z16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.mm.plugin.talkroom.component.IMemberUpdateCallback_AIDL");
            parcelObtain.writeInt(i16);
            parcelObtain.writeInt(i17);
            parcelObtain.writeInt(z16 ? 1 : 0);
            this.f341797d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f341797d;
    }
}
