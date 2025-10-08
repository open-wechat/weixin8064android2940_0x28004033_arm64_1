package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/pay/JsApiReportCrossPlatformPayParameter;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class JsApiReportCrossPlatformPayParameter implements Parcelable {
    public static final Parcelable.Creator<JsApiReportCrossPlatformPayParameter> CREATOR = new s0();

    /* renamed from: d */
    public final String f77679d;

    /* renamed from: e */
    public final String f77680e;

    public JsApiReportCrossPlatformPayParameter(String type, String reportId) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(reportId, "reportId");
        this.f77679d = type;
        this.f77680e = reportId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiReportCrossPlatformPayParameter)) {
            return false;
        }
        JsApiReportCrossPlatformPayParameter jsApiReportCrossPlatformPayParameter = (JsApiReportCrossPlatformPayParameter) obj;
        return kotlin.jvm.internal.o.b(this.f77679d, jsApiReportCrossPlatformPayParameter.f77679d) && kotlin.jvm.internal.o.b(this.f77680e, jsApiReportCrossPlatformPayParameter.f77680e);
    }

    public int hashCode() {
        return (this.f77679d.hashCode() * 31) + this.f77680e.hashCode();
    }

    public String toString() {
        return "JsApiReportCrossPlatformPayParameter(type=" + this.f77679d + ", reportId=" + this.f77680e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f77679d);
        out.writeString(this.f77680e);
    }
}
