package com.tencent.mm.plugin.appbrand.shortlink;

import ac1.a;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/shortlink/AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams implements Parcelable {
    public static final Parcelable.Creator<AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final String f83670d;

    /* renamed from: e, reason: collision with root package name */
    public final String f83671e;

    /* renamed from: f, reason: collision with root package name */
    public final int f83672f;

    /* renamed from: g, reason: collision with root package name */
    public final int f83673g;

    /* renamed from: h, reason: collision with root package name */
    public final String f83674h;

    /* renamed from: i, reason: collision with root package name */
    public final String f83675i;

    public AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams(String appId, String path, int i16, int i17, String shortLink, String userName) {
        o.g(appId, "appId");
        o.g(path, "path");
        o.g(shortLink, "shortLink");
        o.g(userName, "userName");
        this.f83670d = appId;
        this.f83671e = path;
        this.f83672f = i16;
        this.f83673g = i17;
        this.f83674h = shortLink;
        this.f83675i = userName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams)) {
            return false;
        }
        AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams absWxaShortLinkLauncher$WxaShortLinkLaunchParams = (AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams) obj;
        return o.b(this.f83670d, absWxaShortLinkLauncher$WxaShortLinkLaunchParams.f83670d) && o.b(this.f83671e, absWxaShortLinkLauncher$WxaShortLinkLaunchParams.f83671e) && this.f83672f == absWxaShortLinkLauncher$WxaShortLinkLaunchParams.f83672f && this.f83673g == absWxaShortLinkLauncher$WxaShortLinkLaunchParams.f83673g && o.b(this.f83674h, absWxaShortLinkLauncher$WxaShortLinkLaunchParams.f83674h) && o.b(this.f83675i, absWxaShortLinkLauncher$WxaShortLinkLaunchParams.f83675i);
    }

    public int hashCode() {
        return (((((((((this.f83670d.hashCode() * 31) + this.f83671e.hashCode()) * 31) + Integer.hashCode(this.f83672f)) * 31) + Integer.hashCode(this.f83673g)) * 31) + this.f83674h.hashCode()) * 31) + this.f83675i.hashCode();
    }

    public String toString() {
        return "WxaShortLinkLaunchParams(appId=" + this.f83670d + ", path=" + this.f83671e + ", version=" + this.f83672f + ", versionType=" + this.f83673g + ", shortLink=" + this.f83674h + ", userName=" + this.f83675i + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f83670d);
        out.writeString(this.f83671e);
        out.writeInt(this.f83672f);
        out.writeInt(this.f83673g);
        out.writeString(this.f83674h);
        out.writeString(this.f83675i);
    }
}
