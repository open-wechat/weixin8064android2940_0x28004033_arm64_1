package p61;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiOperateRecentUsageList$Companion$Result;

/* loaded from: classes8.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiOperateRecentUsageList$Companion$Result(parcel.readByte() != 0, l.valueOf(String.valueOf(parcel.readString())), String.valueOf(parcel.readString()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOperateRecentUsageList$Companion$Result[i16];
    }
}
