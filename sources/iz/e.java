package iz;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;

/* loaded from: classes6.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new NetworkDeviceInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NetworkDeviceInfo[i16];
    }
}
