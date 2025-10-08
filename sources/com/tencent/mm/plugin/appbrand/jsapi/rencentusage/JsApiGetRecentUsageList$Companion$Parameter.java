package com.tencent.mm.plugin.appbrand.jsapi.rencentusage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p61.a;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/rencentusage/JsApiGetRecentUsageList$Companion$Parameter", "Landroid/os/Parcelable;", "CREATOR", "p61/a", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiGetRecentUsageList$Companion$Parameter implements Parcelable {
    public static final a CREATOR = new a(null);

    /* renamed from: d */
    public final int f77987d;

    /* renamed from: e */
    public final long f77988e;

    /* renamed from: f */
    public final int f77989f;

    public JsApiGetRecentUsageList$Companion$Parameter(int i16, long j16, int i17) {
        this.f77987d = i16;
        this.f77988e = j16;
        this.f77989f = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiGetRecentUsageList$Companion$Parameter)) {
            return false;
        }
        JsApiGetRecentUsageList$Companion$Parameter jsApiGetRecentUsageList$Companion$Parameter = (JsApiGetRecentUsageList$Companion$Parameter) obj;
        return this.f77987d == jsApiGetRecentUsageList$Companion$Parameter.f77987d && this.f77988e == jsApiGetRecentUsageList$Companion$Parameter.f77988e && this.f77989f == jsApiGetRecentUsageList$Companion$Parameter.f77989f;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f77987d) * 31) + Long.hashCode(this.f77988e)) * 31) + Integer.hashCode(this.f77989f);
    }

    public String toString() {
        return "Parameter(count=" + this.f77987d + ", lastUpdateTime=" + this.f77988e + ", requestId=" + this.f77989f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f77987d);
        parcel.writeLong(this.f77988e);
        parcel.writeInt(this.f77989f);
    }
}
