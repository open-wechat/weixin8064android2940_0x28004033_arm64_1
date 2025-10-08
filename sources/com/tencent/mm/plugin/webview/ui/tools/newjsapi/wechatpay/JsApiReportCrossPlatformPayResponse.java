package com.tencent.mm.plugin.webview.ui.tools.newjsapi.wechatpay;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/wechatpay/JsApiReportCrossPlatformPayResponse;", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class JsApiReportCrossPlatformPayResponse implements Parcelable {
    public static final Parcelable.Creator<JsApiReportCrossPlatformPayResponse> CREATOR = new e();

    /* renamed from: d, reason: collision with root package name */
    public final String f176480d;

    public JsApiReportCrossPlatformPayResponse(String sessionId) {
        o.g(sessionId, "sessionId");
        this.f176480d = sessionId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JsApiReportCrossPlatformPayResponse) && o.b(this.f176480d, ((JsApiReportCrossPlatformPayResponse) obj).f176480d);
    }

    public int hashCode() {
        return this.f176480d.hashCode();
    }

    public String toString() {
        return "JsApiReportCrossPlatformPayResponse(sessionId=" + this.f176480d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f176480d);
    }
}
