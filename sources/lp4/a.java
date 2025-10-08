package lp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.pluginsdk.model.lbs.Location;

/* loaded from: classes13.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        Location location = new Location();
        location.f179068d = parcel.readFloat();
        location.f179069e = parcel.readFloat();
        location.f179070f = parcel.readInt();
        location.f179071g = parcel.readInt();
        location.f179072h = parcel.readString();
        location.f179073i = parcel.readString();
        return location;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new Location[i16];
    }
}
