package com.tencent.mm.modelmulti;

import android.os.Parcel;
import android.os.Parcelable;
import dv0.o2;
import dv0.p2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import un4.v;
import wk5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/modelmulti/WxaInfo;", "Landroid/os/Parcelable;", "dv0/o2", "plugin-messenger-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class WxaInfo implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final String f67120d;

    /* renamed from: e, reason: collision with root package name */
    public final String f67121e;

    /* renamed from: f, reason: collision with root package name */
    public final String f67122f;

    /* renamed from: g, reason: collision with root package name */
    public final String f67123g;

    /* renamed from: h, reason: collision with root package name */
    public String f67124h;

    /* renamed from: i, reason: collision with root package name */
    public final int f67125i;

    /* renamed from: m, reason: collision with root package name */
    public final int f67126m;

    /* renamed from: n, reason: collision with root package name */
    public static final o2 f67119n = new o2(null);
    public static final Parcelable.Creator<WxaInfo> CREATOR = new p2();

    public WxaInfo(String appId, String nickname, String iconUrl, String str, String str2, int i16, int i17) {
        o.g(appId, "appId");
        o.g(nickname, "nickname");
        o.g(iconUrl, "iconUrl");
        this.f67120d = appId;
        this.f67121e = nickname;
        this.f67122f = iconUrl;
        this.f67123g = str;
        this.f67124h = str2;
        this.f67125i = i16;
        this.f67126m = i17;
    }

    public final String a() {
        String str = this.f67124h;
        List listB0 = str != null ? n0.b0(str, new String[]{":"}, false, 0, 6, null) : null;
        return (listB0 == null || listB0.size() < 3) ? "" : (String) listB0.get(2);
    }

    public final String b() {
        String str = this.f67124h;
        List listB0 = str != null ? n0.b0(str, new String[]{":"}, false, 0, 6, null) : null;
        return (listB0 == null || listB0.size() < 2) ? "" : (String) listB0.get(1);
    }

    public final v c() {
        v vVar = new v();
        vVar.r(this.f67120d);
        vVar.w(this.f67121e);
        vVar.u(this.f67122f);
        vVar.s(this.f67123g);
        vVar.t(this.f67124h);
        vVar.x(this.f67125i);
        vVar.y(this.f67126m);
        return vVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaInfo)) {
            return false;
        }
        WxaInfo wxaInfo = (WxaInfo) obj;
        return o.b(this.f67120d, wxaInfo.f67120d) && o.b(this.f67121e, wxaInfo.f67121e) && o.b(this.f67122f, wxaInfo.f67122f) && o.b(this.f67123g, wxaInfo.f67123g) && o.b(this.f67124h, wxaInfo.f67124h) && this.f67125i == wxaInfo.f67125i && this.f67126m == wxaInfo.f67126m;
    }

    public int hashCode() {
        int iHashCode = ((((this.f67120d.hashCode() * 31) + this.f67121e.hashCode()) * 31) + this.f67122f.hashCode()) * 31;
        String str = this.f67123g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f67124h;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.f67125i)) * 31) + Integer.hashCode(this.f67126m);
    }

    public String toString() {
        return "WxaInfo(appId=" + this.f67120d + ", nickname=" + this.f67121e + ", iconUrl=" + this.f67122f + ", enterPath=" + this.f67123g + ", forwardSceneNote=" + this.f67124h + ", showSourceView=" + this.f67125i + ", versionType=" + this.f67126m + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f67120d);
        out.writeString(this.f67121e);
        out.writeString(this.f67122f);
        out.writeString(this.f67123g);
        out.writeString(this.f67124h);
        out.writeInt(this.f67125i);
        out.writeInt(this.f67126m);
    }

    public /* synthetic */ WxaInfo(String str, String str2, String str3, String str4, String str5, int i16, int i17, int i18, i iVar) {
        this(str, str2, str3, str4, str5, (i18 & 32) != 0 ? 0 : i16, (i18 & 64) != 0 ? 0 : i17);
    }
}
