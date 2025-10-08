package ml5;

import android.os.Parcel;
import android.os.Parcelable;
import oicq.wlogin_sdk.sharemem.WloginSimpleInfo;

/* loaded from: classes11.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WloginSimpleInfo(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WloginSimpleInfo[i16];
    }
}
