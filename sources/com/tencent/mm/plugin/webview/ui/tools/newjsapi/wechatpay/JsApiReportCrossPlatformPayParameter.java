package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/wechatpay/JsApiReportCrossPlatformPayParameter;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class JsApiReportCrossPlatformPayParameter implements Parcelable {
    public static final Parcelable.Creator<JsApiReportCrossPlatformPayParameter> CREATOR = new d();

    /* renamed from: d */
    public final String f176478d;

    /* renamed from: e */
    public final String f176479e;

    public JsApiReportCrossPlatformPayParameter(String type, String reportId) {
        o.g(type, "type");
        o.g(reportId, "reportId");
        this.f176478d = type;
        this.f176479e = reportId;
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
        return o.b(this.f176478d, jsApiReportCrossPlatformPayParameter.f176478d) && o.b(this.f176479e, jsApiReportCrossPlatformPayParameter.f176479e);
    }

    public int hashCode() {
        return (this.f176478d.hashCode() * 31) + this.f176479e.hashCode();
    }

    public String toString() {
        return "JsApiReportCrossPlatformPayParameter(type=" + this.f176478d + ", reportId=" + this.f176479e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f176478d);
        out.writeString(this.f176479e);
    }
}
