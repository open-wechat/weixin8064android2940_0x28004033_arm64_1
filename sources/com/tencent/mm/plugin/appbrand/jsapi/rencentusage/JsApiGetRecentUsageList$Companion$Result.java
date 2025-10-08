package com.tencent.mm.plugin.appbrand.jsapi.rencentusage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p61.b;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/rencentusage/JsApiGetRecentUsageList$Companion$Result", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiGetRecentUsageList$Companion$Result implements Parcelable {
    public static final Parcelable.Creator<JsApiGetRecentUsageList$Companion$Result> CREATOR = new b();

    /* renamed from: d */
    public final String f77990d;

    /* renamed from: e */
    public final int f77991e;

    /* renamed from: f */
    public final String f77992f;

    public JsApiGetRecentUsageList$Companion$Result(String data, int i16, String errorMsg) {
        o.g(data, "data");
        o.g(errorMsg, "errorMsg");
        this.f77990d = data;
        this.f77991e = i16;
        this.f77992f = errorMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiGetRecentUsageList$Companion$Result)) {
            return false;
        }
        JsApiGetRecentUsageList$Companion$Result jsApiGetRecentUsageList$Companion$Result = (JsApiGetRecentUsageList$Companion$Result) obj;
        return o.b(this.f77990d, jsApiGetRecentUsageList$Companion$Result.f77990d) && this.f77991e == jsApiGetRecentUsageList$Companion$Result.f77991e && o.b(this.f77992f, jsApiGetRecentUsageList$Companion$Result.f77992f);
    }

    public int hashCode() {
        return (((this.f77990d.hashCode() * 31) + Integer.hashCode(this.f77991e)) * 31) + this.f77992f.hashCode();
    }

    public String toString() {
        return "Result(data=" + this.f77990d + ", errorCode=" + this.f77991e + ", errorMsg=" + this.f77992f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f77990d);
        parcel.writeInt(this.f77991e);
        parcel.writeString(this.f77992f);
    }
}
