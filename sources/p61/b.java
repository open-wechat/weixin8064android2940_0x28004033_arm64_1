package p61;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Result;

/* loaded from: classes8.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        kotlin.jvm.internal.o.d(string);
        int i16 = parcel.readInt();
        String string2 = parcel.readString();
        kotlin.jvm.internal.o.d(string2);
        return new JsApiGetRecentUsageList$Companion$Result(string, i16, string2);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiGetRecentUsageList$Companion$Result[i16];
    }
}
