package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiResponse", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiChooseBizPoi$BizPoiResponse implements Parcelable {
    public static final Parcelable.Creator<JsApiChooseBizPoi$BizPoiResponse> CREATOR = new d();

    /* renamed from: d */
    public final int f75442d;

    /* renamed from: e */
    public final JsApiChooseBizPoi$BizPoiLaunchResponse f75443e;

    /* renamed from: f */
    public final JsApiChooseBizPoi$BizPoiTaskResponse f75444f;

    public JsApiChooseBizPoi$BizPoiResponse(int i16, JsApiChooseBizPoi$BizPoiLaunchResponse jsApiChooseBizPoi$BizPoiLaunchResponse, JsApiChooseBizPoi$BizPoiTaskResponse jsApiChooseBizPoi$BizPoiTaskResponse) {
        this.f75442d = i16;
        this.f75443e = jsApiChooseBizPoi$BizPoiLaunchResponse;
        this.f75444f = jsApiChooseBizPoi$BizPoiTaskResponse;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiChooseBizPoi$BizPoiResponse)) {
            return false;
        }
        JsApiChooseBizPoi$BizPoiResponse jsApiChooseBizPoi$BizPoiResponse = (JsApiChooseBizPoi$BizPoiResponse) obj;
        return this.f75442d == jsApiChooseBizPoi$BizPoiResponse.f75442d && kotlin.jvm.internal.o.b(this.f75443e, jsApiChooseBizPoi$BizPoiResponse.f75443e) && kotlin.jvm.internal.o.b(this.f75444f, jsApiChooseBizPoi$BizPoiResponse.f75444f);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f75442d) * 31;
        JsApiChooseBizPoi$BizPoiLaunchResponse jsApiChooseBizPoi$BizPoiLaunchResponse = this.f75443e;
        int iHashCode2 = (iHashCode + (jsApiChooseBizPoi$BizPoiLaunchResponse == null ? 0 : jsApiChooseBizPoi$BizPoiLaunchResponse.hashCode())) * 31;
        JsApiChooseBizPoi$BizPoiTaskResponse jsApiChooseBizPoi$BizPoiTaskResponse = this.f75444f;
        return iHashCode2 + (jsApiChooseBizPoi$BizPoiTaskResponse != null ? jsApiChooseBizPoi$BizPoiTaskResponse.hashCode() : 0);
    }

    public String toString() {
        return "BizPoiResponse(responseType=" + this.f75442d + ", launchResponse=" + this.f75443e + ", selectResponse=" + this.f75444f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f75442d);
        JsApiChooseBizPoi$BizPoiLaunchResponse jsApiChooseBizPoi$BizPoiLaunchResponse = this.f75443e;
        if (jsApiChooseBizPoi$BizPoiLaunchResponse == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            jsApiChooseBizPoi$BizPoiLaunchResponse.writeToParcel(out, i16);
        }
        JsApiChooseBizPoi$BizPoiTaskResponse jsApiChooseBizPoi$BizPoiTaskResponse = this.f75444f;
        if (jsApiChooseBizPoi$BizPoiTaskResponse == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            jsApiChooseBizPoi$BizPoiTaskResponse.writeToParcel(out, i16);
        }
    }
}
