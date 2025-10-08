package com.tencent.mm.plugin.appbrand.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import java.util.Arrays;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/service/AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest implements Parcelable {
    public static final Parcelable.Creator<AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest> CREATOR = new b();

    /* renamed from: d */
    public final String f83446d;

    /* renamed from: e */
    public final WxaPkgWrappingInfo f83447e;

    /* renamed from: f */
    public final String[] f83448f;

    public AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest(String appId, WxaPkgWrappingInfo appPkgHolder, String[] scriptFilePaths) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(appPkgHolder, "appPkgHolder");
        kotlin.jvm.internal.o.g(scriptFilePaths, "scriptFilePaths");
        this.f83446d = appId;
        this.f83447e = appPkgHolder;
        this.f83448f = scriptFilePaths;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest)) {
            return false;
        }
        AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest appBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest = (AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest) obj;
        return kotlin.jvm.internal.o.b(this.f83446d, appBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest.f83446d) && kotlin.jvm.internal.o.b(this.f83447e, appBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest.f83447e) && kotlin.jvm.internal.o.b(this.f83448f, appBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest.f83448f);
    }

    public int hashCode() {
        return (((this.f83446d.hashCode() * 31) + this.f83447e.hashCode()) * 31) + Arrays.hashCode(this.f83448f);
    }

    public String toString() {
        return "IPCPreCompileRequest(appId=" + this.f83446d + ", appPkgHolder=" + this.f83447e + ", scriptFilePaths=" + Arrays.toString(this.f83448f) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f83446d);
        out.writeParcelable(this.f83447e, i16);
        out.writeStringArray(this.f83448f);
    }
}
