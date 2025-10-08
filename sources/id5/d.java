package id5;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.soter.soterserver.SoterDeviceResult;

/* loaded from: classes.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SoterDeviceResult(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SoterDeviceResult[i16];
    }
}
