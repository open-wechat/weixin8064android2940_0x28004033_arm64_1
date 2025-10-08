package h21;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;

/* loaded from: classes7.dex */
public class h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandLaunchFromNotifyReferrer(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandLaunchFromNotifyReferrer[i16];
    }
}
