package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiGpsInfo", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiChooseBizPoi$BizPoiGpsInfo implements Parcelable {
    public static final Parcelable.Creator<JsApiChooseBizPoi$BizPoiGpsInfo> CREATOR = new b();

    /* renamed from: d */
    public final double f75439d;

    /* renamed from: e */
    public final double f75440e;

    public JsApiChooseBizPoi$BizPoiGpsInfo(double d16, double d17) {
        this.f75439d = d16;
        this.f75440e = d17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiChooseBizPoi$BizPoiGpsInfo)) {
            return false;
        }
        JsApiChooseBizPoi$BizPoiGpsInfo jsApiChooseBizPoi$BizPoiGpsInfo = (JsApiChooseBizPoi$BizPoiGpsInfo) obj;
        return Double.compare(this.f75439d, jsApiChooseBizPoi$BizPoiGpsInfo.f75439d) == 0 && Double.compare(this.f75440e, jsApiChooseBizPoi$BizPoiGpsInfo.f75440e) == 0;
    }

    public int hashCode() {
        return (Double.hashCode(this.f75439d) * 31) + Double.hashCode(this.f75440e);
    }

    public String toString() {
        return "BizPoiGpsInfo(latitude=" + this.f75439d + ", longitude=" + this.f75440e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeDouble(this.f75439d);
        out.writeDouble(this.f75440e);
    }
}
