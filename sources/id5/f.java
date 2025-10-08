package id5;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.soter.soterserver.SoterExtraParam;

/* loaded from: classes10.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SoterExtraParam(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SoterExtraParam[i16];
    }
}
