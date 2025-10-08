package id5;

import android.os.IBinder;
import android.os.Parcel;
import com.tencent.soter.soterserver.SoterExtraParam;

/* loaded from: classes10.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f269448d;

    public a(IBinder iBinder) {
        this.f269448d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f269448d;
    }

    public SoterExtraParam d(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
            parcelObtain.writeString(str);
            if (!this.f269448d.transact(13, parcelObtain, parcelObtain2, 0)) {
                int i16 = b.f269449d;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? SoterExtraParam.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public int e(int i16) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
            parcelObtain.writeInt(i16);
            if (!this.f269448d.transact(7, parcelObtain, parcelObtain2, 0)) {
                int i17 = b.f269449d;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
