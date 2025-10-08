package k21;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingEnterFullscreenIPCData;

/* loaded from: classes8.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CustomLoadingEnterFullscreenIPCData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CustomLoadingEnterFullscreenIPCData[i16];
    }
}
