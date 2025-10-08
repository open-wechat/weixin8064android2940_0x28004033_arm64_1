package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiLaunchResponse", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiChooseBizPoi$BizPoiLaunchResponse implements Parcelable {
    public static final Parcelable.Creator<JsApiChooseBizPoi$BizPoiLaunchResponse> CREATOR = new c();

    /* renamed from: d */
    public final Intent f75441d;

    public JsApiChooseBizPoi$BizPoiLaunchResponse(Intent intent) {
        this.f75441d = intent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JsApiChooseBizPoi$BizPoiLaunchResponse) && kotlin.jvm.internal.o.b(this.f75441d, ((JsApiChooseBizPoi$BizPoiLaunchResponse) obj).f75441d);
    }

    public int hashCode() {
        Intent intent = this.f75441d;
        if (intent == null) {
            return 0;
        }
        return intent.hashCode();
    }

    public String toString() {
        return "BizPoiLaunchResponse(startIntent=" + this.f75441d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeParcelable(this.f75441d, i16);
    }
}
