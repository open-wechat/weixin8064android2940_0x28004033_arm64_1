package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/pay/JsApiReportCrossPlatformPayResponse;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class JsApiReportCrossPlatformPayResponse implements Parcelable {
    public static final Parcelable.Creator<JsApiReportCrossPlatformPayResponse> CREATOR = new t0();

    /* renamed from: d, reason: collision with root package name */
    public final String f77681d;

    public JsApiReportCrossPlatformPayResponse(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        this.f77681d = sessionId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JsApiReportCrossPlatformPayResponse) && kotlin.jvm.internal.o.b(this.f77681d, ((JsApiReportCrossPlatformPayResponse) obj).f77681d);
    }

    public int hashCode() {
        return this.f77681d.hashCode();
    }

    public String toString() {
        return "JsApiReportCrossPlatformPayResponse(sessionId=" + this.f77681d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f77681d);
    }
}
