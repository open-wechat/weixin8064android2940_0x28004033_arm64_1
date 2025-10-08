package ml5;

import android.os.Parcel;
import android.os.Parcelable;
import oicq.wlogin_sdk.sharemem.WloginLoginInfo;

/* loaded from: classes10.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WloginLoginInfo(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WloginLoginInfo[i16];
    }
}
