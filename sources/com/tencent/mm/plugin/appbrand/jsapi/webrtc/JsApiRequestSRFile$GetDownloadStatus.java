package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/webrtc/JsApiRequestSRFile$GetDownloadStatus", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class JsApiRequestSRFile$GetDownloadStatus implements Parcelable {
    public static final Parcelable.Creator<JsApiRequestSRFile$GetDownloadStatus> CREATOR = new p();

    /* renamed from: d, reason: collision with root package name */
    public final int f78866d;

    public JsApiRequestSRFile$GetDownloadStatus(int i16) {
        this.f78866d = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f78866d);
    }
}
