package k21;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingUpdateRecordIPCData;

/* loaded from: classes8.dex */
public class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CustomLoadingUpdateRecordIPCData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CustomLoadingUpdateRecordIPCData[i16];
    }
}
