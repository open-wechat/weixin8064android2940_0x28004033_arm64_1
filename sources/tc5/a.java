package tc5;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class a extends sc5.j {
    @Override // sc5.j
    public String b(Context context, IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            iBinder.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // sc5.j
    public Intent e() {
        Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
        intent.setClassName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService");
        return intent;
    }
}
