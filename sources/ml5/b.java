package ml5;

import android.os.Parcel;
import android.os.Parcelable;
import oicq.wlogin_sdk.sharemem.WloginSigInfo;

/* loaded from: classes15.dex */
public class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WloginSigInfo(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WloginSigInfo[i16];
    }
}
