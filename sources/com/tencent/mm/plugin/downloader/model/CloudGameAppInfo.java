package com.tencent.mm.plugin.downloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/downloader/model/CloudGameAppInfo;", "Landroid/os/Parcelable;", "plugin-downloader_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final /* data */ class CloudGameAppInfo implements Parcelable {
    public static final Parcelable.Creator<CloudGameAppInfo> CREATOR = new a();

    /* renamed from: d */
    public final String f91554d;

    /* renamed from: e */
    public final String f91555e;

    /* renamed from: f */
    public final String f91556f;

    /* renamed from: g */
    public final String f91557g;

    /* renamed from: h */
    public final String f91558h;

    /* renamed from: i */
    public final String f91559i;

    /* renamed from: m */
    public final String f91560m;

    /* renamed from: n */
    public final String f91561n;

    /* renamed from: o */
    public final String f91562o;

    /* renamed from: p */
    public final String f91563p;

    /* renamed from: q */
    public final long f91564q;

    /* renamed from: r */
    public final String f91565r;

    /* renamed from: s */
    public final String f91566s;

    /* renamed from: t */
    public final String f91567t;

    /* renamed from: u */
    public final int f91568u;

    public CloudGameAppInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, long j16, String str11, String str12, String str13, int i16) {
        this.f91554d = str;
        this.f91555e = str2;
        this.f91556f = str3;
        this.f91557g = str4;
        this.f91558h = str5;
        this.f91559i = str6;
        this.f91560m = str7;
        this.f91561n = str8;
        this.f91562o = str9;
        this.f91563p = str10;
        this.f91564q = j16;
        this.f91565r = str11;
        this.f91566s = str12;
        this.f91567t = str13;
        this.f91568u = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudGameAppInfo)) {
            return false;
        }
        CloudGameAppInfo cloudGameAppInfo = (CloudGameAppInfo) obj;
        return kotlin.jvm.internal.o.b(this.f91554d, cloudGameAppInfo.f91554d) && kotlin.jvm.internal.o.b(this.f91555e, cloudGameAppInfo.f91555e) && kotlin.jvm.internal.o.b(this.f91556f, cloudGameAppInfo.f91556f) && kotlin.jvm.internal.o.b(this.f91557g, cloudGameAppInfo.f91557g) && kotlin.jvm.internal.o.b(this.f91558h, cloudGameAppInfo.f91558h) && kotlin.jvm.internal.o.b(this.f91559i, cloudGameAppInfo.f91559i) && kotlin.jvm.internal.o.b(this.f91560m, cloudGameAppInfo.f91560m) && kotlin.jvm.internal.o.b(this.f91561n, cloudGameAppInfo.f91561n) && kotlin.jvm.internal.o.b(this.f91562o, cloudGameAppInfo.f91562o) && kotlin.jvm.internal.o.b(this.f91563p, cloudGameAppInfo.f91563p) && this.f91564q == cloudGameAppInfo.f91564q && kotlin.jvm.internal.o.b(this.f91565r, cloudGameAppInfo.f91565r) && kotlin.jvm.internal.o.b(this.f91566s, cloudGameAppInfo.f91566s) && kotlin.jvm.internal.o.b(this.f91567t, cloudGameAppInfo.f91567t) && this.f91568u == cloudGameAppInfo.f91568u;
    }

    public int hashCode() {
        String str = this.f91554d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f91555e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f91556f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f91557g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f91558h;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f91559i;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f91560m;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f91561n;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f91562o;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f91563p;
        int iHashCode10 = (((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + Long.hashCode(this.f91564q)) * 31;
        String str11 = this.f91565r;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f91566s;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f91567t;
        return ((iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31) + Integer.hashCode(this.f91568u);
    }

    public String toString() {
        return "CloudGameAppInfo(appName=" + this.f91554d + ", iconUrl=" + this.f91555e + ", appId=" + this.f91556f + ", packageName=" + this.f91557g + ", developer=" + this.f91558h + ", operator=" + this.f91559i + ", pkgVersion=" + this.f91560m + ", privilegesUrl=" + this.f91561n + ", privacyUrl=" + this.f91562o + ", featureUrl=" + this.f91563p + ", packageSize=" + this.f91564q + ", downloadUrl=" + this.f91565r + ", alternativeDownloadUrl=" + this.f91566s + ", packageMd5=" + this.f91567t + ", downloaderType=" + this.f91568u + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f91554d);
        out.writeString(this.f91555e);
        out.writeString(this.f91556f);
        out.writeString(this.f91557g);
        out.writeString(this.f91558h);
        out.writeString(this.f91559i);
        out.writeString(this.f91560m);
        out.writeString(this.f91561n);
        out.writeString(this.f91562o);
        out.writeString(this.f91563p);
        out.writeLong(this.f91564q);
        out.writeString(this.f91565r);
        out.writeString(this.f91566s);
        out.writeString(this.f91567t);
        out.writeInt(this.f91568u);
    }
}
