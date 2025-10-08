package ol5;

import android.os.Parcel;
import android.os.Parcelable;
import oicq.wlogin_sdk.tools.ErrMsg;

/* loaded from: classes11.dex */
public class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ErrMsg(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ErrMsg[i16];
    }
}
