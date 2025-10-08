package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/AppBrandCgiPrefetchedResp;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandCgiPrefetchedResp implements Parcelable {
    public static final Parcelable.Creator<AppBrandCgiPrefetchedResp> CREATOR = new w();

    /* renamed from: d */
    public final String f79463d;

    /* renamed from: e */
    public final int f79464e;

    /* renamed from: f */
    public final String f79465f;

    public AppBrandCgiPrefetchedResp(String result, int i16, String errMsg) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f79463d = result;
        this.f79464e = i16;
        this.f79465f = errMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandCgiPrefetchedResp)) {
            return false;
        }
        AppBrandCgiPrefetchedResp appBrandCgiPrefetchedResp = (AppBrandCgiPrefetchedResp) obj;
        return kotlin.jvm.internal.o.b(this.f79463d, appBrandCgiPrefetchedResp.f79463d) && this.f79464e == appBrandCgiPrefetchedResp.f79464e && kotlin.jvm.internal.o.b(this.f79465f, appBrandCgiPrefetchedResp.f79465f);
    }

    public int hashCode() {
        return (((this.f79463d.hashCode() * 31) + Integer.hashCode(this.f79464e)) * 31) + this.f79465f.hashCode();
    }

    public String toString() {
        return "AppBrandCgiPrefetchedResp(result=" + this.f79463d + ", errCode=" + this.f79464e + ", errMsg=" + this.f79465f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f79463d);
        out.writeInt(this.f79464e);
        out.writeString(this.f79465f);
    }
}
