package x03;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.location.model.LocationInfo;

/* loaded from: classes13.dex */
public class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        LocationInfo locationInfo = new LocationInfo();
        locationInfo.f135914d = parcel.readString();
        locationInfo.f135915e = parcel.readDouble();
        locationInfo.f135916f = parcel.readDouble();
        locationInfo.f135917g = parcel.readInt();
        locationInfo.f135918h = parcel.readString();
        locationInfo.f135919i = parcel.readString();
        locationInfo.f135920m = parcel.readString();
        locationInfo.f135921n = parcel.readString();
        locationInfo.f135922o = parcel.readInt();
        locationInfo.f135924q = parcel.readInt() == 1;
        locationInfo.f135925r = parcel.readString();
        locationInfo.f135926s = parcel.readString();
        locationInfo.f135927t = parcel.readString();
        locationInfo.f135928u = parcel.readFloat();
        locationInfo.f135929v = parcel.readString();
        locationInfo.f135930w = parcel.readString();
        return locationInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LocationInfo[i16];
    }
}
