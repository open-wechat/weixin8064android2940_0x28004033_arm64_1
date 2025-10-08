package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/PublishTextStatusParams;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class PublishTextStatusParams implements Parcelable {
    public static final Parcelable.Creator<PublishTextStatusParams> CREATOR = new bf();

    /* renamed from: d */
    public final String f74239d;

    /* renamed from: e */
    public final String f74240e;

    public PublishTextStatusParams(String appId, String token) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(token, "token");
        this.f74239d = appId;
        this.f74240e = token;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PublishTextStatusParams(appId='" + this.f74239d + "', token='" + this.f74240e + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f74239d);
        out.writeString(this.f74240e);
    }
}
