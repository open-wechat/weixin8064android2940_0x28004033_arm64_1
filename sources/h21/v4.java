package h21;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo;

/* loaded from: classes7.dex */
public class v4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WxaAttributes$WxaEntryInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaAttributes$WxaEntryInfo[i16];
    }
}
