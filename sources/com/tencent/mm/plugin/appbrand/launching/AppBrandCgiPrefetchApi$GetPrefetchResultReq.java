package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/launching/AppBrandCgiPrefetchApi$GetPrefetchResultReq", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class AppBrandCgiPrefetchApi$GetPrefetchResultReq implements Parcelable {
    public static final Parcelable.Creator<AppBrandCgiPrefetchApi$GetPrefetchResultReq> CREATOR = new m();

    /* renamed from: d */
    public final String f79459d;

    /* renamed from: e */
    public final int f79460e;

    /* renamed from: f */
    public final boolean f79461f;

    /* renamed from: g */
    public final long f79462g;

    public AppBrandCgiPrefetchApi$GetPrefetchResultReq(String instanceId, int i16, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        this.f79459d = instanceId;
        this.f79460e = i16;
        this.f79461f = z16;
        this.f79462g = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandCgiPrefetchApi$GetPrefetchResultReq)) {
            return false;
        }
        AppBrandCgiPrefetchApi$GetPrefetchResultReq appBrandCgiPrefetchApi$GetPrefetchResultReq = (AppBrandCgiPrefetchApi$GetPrefetchResultReq) obj;
        return kotlin.jvm.internal.o.b(this.f79459d, appBrandCgiPrefetchApi$GetPrefetchResultReq.f79459d) && this.f79460e == appBrandCgiPrefetchApi$GetPrefetchResultReq.f79460e && this.f79461f == appBrandCgiPrefetchApi$GetPrefetchResultReq.f79461f && this.f79462g == appBrandCgiPrefetchApi$GetPrefetchResultReq.f79462g;
    }

    public int hashCode() {
        return (((((this.f79459d.hashCode() * 31) + Integer.hashCode(this.f79460e)) * 31) + Boolean.hashCode(this.f79461f)) * 31) + Long.hashCode(this.f79462g);
    }

    public String toString() {
        return "GetPrefetchResultReq(instanceId=" + this.f79459d + ", prefetchType=" + this.f79460e + ", pull=" + this.f79461f + ", timeout=" + this.f79462g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f79459d);
        out.writeInt(this.f79460e);
        out.writeInt(this.f79461f ? 1 : 0);
        out.writeLong(this.f79462g);
    }
}
