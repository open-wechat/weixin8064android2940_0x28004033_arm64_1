package h21;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionCoverImageInfo;

/* loaded from: classes8.dex */
public class x4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WxaAttributes$WxaVersionCoverImageInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaAttributes$WxaVersionCoverImageInfo[i16];
    }
}
