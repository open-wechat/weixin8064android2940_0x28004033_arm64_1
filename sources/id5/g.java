package id5;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.soter.soterserver.SoterSessionResult;

/* loaded from: classes10.dex */
public class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SoterSessionResult(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SoterSessionResult[i16];
    }
}
