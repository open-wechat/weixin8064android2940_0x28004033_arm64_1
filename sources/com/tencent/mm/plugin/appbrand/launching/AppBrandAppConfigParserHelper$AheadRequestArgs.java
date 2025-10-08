package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/launching/AppBrandAppConfigParserHelper$AheadRequestArgs", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandAppConfigParserHelper$AheadRequestArgs implements Parcelable {
    public static final Parcelable.Creator<AppBrandAppConfigParserHelper$AheadRequestArgs> CREATOR = new d();

    /* renamed from: d */
    public final String f79454d;

    /* renamed from: e */
    public final String f79455e;

    /* renamed from: f */
    public final boolean f79456f;

    /* renamed from: g */
    public final boolean f79457g;

    /* renamed from: h */
    public final WxaPkgWrappingInfo f79458h;

    public AppBrandAppConfigParserHelper$AheadRequestArgs(String wxaLaunchInstanceId, String appId, boolean z16, boolean z17, WxaPkgWrappingInfo pkgWrappingInfo) {
        kotlin.jvm.internal.o.g(wxaLaunchInstanceId, "wxaLaunchInstanceId");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pkgWrappingInfo, "pkgWrappingInfo");
        this.f79454d = wxaLaunchInstanceId;
        this.f79455e = appId;
        this.f79456f = z16;
        this.f79457g = z17;
        this.f79458h = pkgWrappingInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandAppConfigParserHelper$AheadRequestArgs)) {
            return false;
        }
        AppBrandAppConfigParserHelper$AheadRequestArgs appBrandAppConfigParserHelper$AheadRequestArgs = (AppBrandAppConfigParserHelper$AheadRequestArgs) obj;
        return kotlin.jvm.internal.o.b(this.f79454d, appBrandAppConfigParserHelper$AheadRequestArgs.f79454d) && kotlin.jvm.internal.o.b(this.f79455e, appBrandAppConfigParserHelper$AheadRequestArgs.f79455e) && this.f79456f == appBrandAppConfigParserHelper$AheadRequestArgs.f79456f && this.f79457g == appBrandAppConfigParserHelper$AheadRequestArgs.f79457g && kotlin.jvm.internal.o.b(this.f79458h, appBrandAppConfigParserHelper$AheadRequestArgs.f79458h);
    }

    public int hashCode() {
        return (((((((this.f79454d.hashCode() * 31) + this.f79455e.hashCode()) * 31) + Boolean.hashCode(this.f79456f)) * 31) + Boolean.hashCode(this.f79457g)) * 31) + this.f79458h.hashCode();
    }

    public String toString() {
        return "AheadRequestArgs(wxaLaunchInstanceId=" + this.f79454d + ", appId=" + this.f79455e + ", isGame=" + this.f79456f + ", forceLightMode=" + this.f79457g + ", pkgWrappingInfo=" + this.f79458h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f79454d);
        out.writeString(this.f79455e);
        out.writeInt(this.f79456f ? 1 : 0);
        out.writeInt(this.f79457g ? 1 : 0);
        out.writeParcelable(this.f79458h, i16);
    }
}
