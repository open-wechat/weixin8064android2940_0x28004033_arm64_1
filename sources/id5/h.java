package id5;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.soter.soterserver.SoterSignResult;

/* loaded from: classes10.dex */
public class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SoterSignResult(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SoterSignResult[i16];
    }
}
