package com.tencent.mm.plugin.appbrand.shortlink.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import bc1.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/shortlink/cgi/WxaShortLinkInfo;", "Landroid/os/Parcelable;", "data-model_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class WxaShortLinkInfo implements Parcelable {
    public static final Parcelable.Creator<WxaShortLinkInfo> CREATOR = new d();

    /* renamed from: d, reason: collision with root package name */
    public final String f83679d;

    /* renamed from: e, reason: collision with root package name */
    public final String f83680e;

    /* renamed from: f, reason: collision with root package name */
    public final String f83681f;

    /* renamed from: g, reason: collision with root package name */
    public final int f83682g;

    /* renamed from: h, reason: collision with root package name */
    public final int f83683h;

    /* renamed from: i, reason: collision with root package name */
    public final String f83684i;

    /* renamed from: m, reason: collision with root package name */
    public final String f83685m;

    public WxaShortLinkInfo(String appId, String pageTitle, String path, int i16, int i17, String nickName, String userName) {
        o.g(appId, "appId");
        o.g(pageTitle, "pageTitle");
        o.g(path, "path");
        o.g(nickName, "nickName");
        o.g(userName, "userName");
        this.f83679d = appId;
        this.f83680e = pageTitle;
        this.f83681f = path;
        this.f83682g = i16;
        this.f83683h = i17;
        this.f83684i = nickName;
        this.f83685m = userName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaShortLinkInfo)) {
            return false;
        }
        WxaShortLinkInfo wxaShortLinkInfo = (WxaShortLinkInfo) obj;
        return o.b(this.f83679d, wxaShortLinkInfo.f83679d) && o.b(this.f83680e, wxaShortLinkInfo.f83680e) && o.b(this.f83681f, wxaShortLinkInfo.f83681f) && this.f83682g == wxaShortLinkInfo.f83682g && this.f83683h == wxaShortLinkInfo.f83683h && o.b(this.f83684i, wxaShortLinkInfo.f83684i) && o.b(this.f83685m, wxaShortLinkInfo.f83685m);
    }

    public int hashCode() {
        return (((((((((((this.f83679d.hashCode() * 31) + this.f83680e.hashCode()) * 31) + this.f83681f.hashCode()) * 31) + Integer.hashCode(this.f83682g)) * 31) + Integer.hashCode(this.f83683h)) * 31) + this.f83684i.hashCode()) * 31) + this.f83685m.hashCode();
    }

    public String toString() {
        return "WxaShortLinkInfo(appId='" + this.f83679d + "', pageTitle='" + this.f83680e + "', path='" + this.f83681f + "', version=" + this.f83682g + ", versionType=" + this.f83683h + ", nickName='" + this.f83684i + "', userName=" + this.f83685m + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f83679d);
        out.writeString(this.f83680e);
        out.writeString(this.f83681f);
        out.writeInt(this.f83682g);
        out.writeInt(this.f83683h);
        out.writeString(this.f83684i);
        out.writeString(this.f83685m);
    }
}
