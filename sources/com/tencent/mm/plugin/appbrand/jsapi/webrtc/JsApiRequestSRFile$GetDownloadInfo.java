package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/webrtc/JsApiRequestSRFile$GetDownloadInfo", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class JsApiRequestSRFile$GetDownloadInfo implements Parcelable {
    public static final Parcelable.Creator<JsApiRequestSRFile$GetDownloadInfo> CREATOR = new o();

    /* renamed from: d */
    public final String f78864d;

    /* renamed from: e */
    public final String f78865e;

    public JsApiRequestSRFile$GetDownloadInfo(String cdnUrl, String fileMd5) {
        kotlin.jvm.internal.o.g(cdnUrl, "cdnUrl");
        kotlin.jvm.internal.o.g(fileMd5, "fileMd5");
        this.f78864d = cdnUrl;
        this.f78865e = fileMd5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f78864d);
        out.writeString(this.f78865e);
    }
}
