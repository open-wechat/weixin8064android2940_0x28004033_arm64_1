package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiTaskRequest", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiChooseBizPoi$BizPoiTaskRequest implements Parcelable {
    public static final Parcelable.Creator<JsApiChooseBizPoi$BizPoiTaskRequest> CREATOR = new e();

    /* renamed from: d */
    public final String f75445d;

    /* renamed from: e */
    public final JsApiChooseBizPoi$BizPoiGpsInfo f75446e;

    /* renamed from: f */
    public final List f75447f;

    public JsApiChooseBizPoi$BizPoiTaskRequest(String str, JsApiChooseBizPoi$BizPoiGpsInfo deviceGpsInfo, List imgGpsInfoList) {
        kotlin.jvm.internal.o.g(deviceGpsInfo, "deviceGpsInfo");
        kotlin.jvm.internal.o.g(imgGpsInfoList, "imgGpsInfoList");
        this.f75445d = str;
        this.f75446e = deviceGpsInfo;
        this.f75447f = imgGpsInfoList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiChooseBizPoi$BizPoiTaskRequest)) {
            return false;
        }
        JsApiChooseBizPoi$BizPoiTaskRequest jsApiChooseBizPoi$BizPoiTaskRequest = (JsApiChooseBizPoi$BizPoiTaskRequest) obj;
        return kotlin.jvm.internal.o.b(this.f75445d, jsApiChooseBizPoi$BizPoiTaskRequest.f75445d) && kotlin.jvm.internal.o.b(this.f75446e, jsApiChooseBizPoi$BizPoiTaskRequest.f75446e) && kotlin.jvm.internal.o.b(this.f75447f, jsApiChooseBizPoi$BizPoiTaskRequest.f75447f);
    }

    public int hashCode() {
        String str = this.f75445d;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.f75446e.hashCode()) * 31) + this.f75447f.hashCode();
    }

    public String toString() {
        return "BizPoiTaskRequest(bizUin=" + this.f75445d + ", deviceGpsInfo=" + this.f75446e + ", imgGpsInfoList=" + this.f75447f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f75445d);
        this.f75446e.writeToParcel(out, i16);
        List list = this.f75447f;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((JsApiChooseBizPoi$BizPoiGpsInfo) it.next()).writeToParcel(out, i16);
        }
    }
}
