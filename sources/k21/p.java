package k21;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingUtil$NeedHistoryListMessage;

/* loaded from: classes8.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new CustomLoadingUtil$NeedHistoryListMessage(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CustomLoadingUtil$NeedHistoryListMessage[i16];
    }
}
