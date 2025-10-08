package p61;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiOperateRecentUsageList$Companion$Parameter;

/* loaded from: classes8.dex */
public final class m implements Parcelable.Creator {
    public m(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiOperateRecentUsageList$Companion$Parameter(k.valueOf(String.valueOf(parcel.readString())), String.valueOf(parcel.readString()), String.valueOf(parcel.readString()), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOperateRecentUsageList$Companion$Parameter[i16];
    }
}
