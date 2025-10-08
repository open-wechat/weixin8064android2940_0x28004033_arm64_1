package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class LocalUsageInfo implements Parcelable {
    public static final Parcelable.Creator<LocalUsageInfo> CREATOR = new g6();

    /* renamed from: d */
    public final String f71954d;

    /* renamed from: e */
    public final String f71955e;

    /* renamed from: f */
    public final int f71956f;

    /* renamed from: g */
    public final int f71957g;

    /* renamed from: h */
    public final String f71958h;

    /* renamed from: i */
    public String f71959i;

    /* renamed from: m */
    public final String f71960m;

    /* renamed from: n */
    public final String f71961n;

    /* renamed from: o */
    public final boolean f71962o;

    /* renamed from: p */
    public final long f71963p;

    /* renamed from: q */
    public final long f71964q;

    /* renamed from: r */
    public final boolean f71965r;

    /* renamed from: s */
    public final String f71966s;

    /* renamed from: t */
    public String f71967t;

    /* renamed from: u */
    public AppBrandCommUseInfo f71968u;

    public LocalUsageInfo(String str, String str2, int i16, int i17, String str3, String str4, String str5, boolean z16, long j16, long j17, boolean z17, String str6) {
        this.f71959i = "";
        this.f71967t = "";
        this.f71954d = str;
        this.f71955e = str2;
        this.f71956f = i16;
        this.f71957g = i17;
        this.f71958h = str3;
        this.f71960m = str4;
        this.f71961n = str5;
        this.f71962o = z16;
        this.f71963p = j16;
        this.f71964q = j17;
        this.f71965r = z17;
        this.f71966s = str6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f71954d);
        parcel.writeString(this.f71955e);
        parcel.writeInt(this.f71956f);
        parcel.writeInt(this.f71957g);
        parcel.writeString(this.f71958h);
        parcel.writeString(this.f71959i);
        parcel.writeString(this.f71960m);
        parcel.writeString(this.f71961n);
        parcel.writeByte(this.f71962o ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f71963p);
        parcel.writeLong(this.f71964q);
        parcel.writeByte(this.f71965r ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f71966s);
        parcel.writeString(this.f71967t);
        parcel.writeParcelable(this.f71968u, i16);
    }

    public LocalUsageInfo(String str, String str2, int i16, int i17, String str3, String str4, String str5, boolean z16, long j16, long j17) {
        this(str, str2, i16, i17, str3, str4, str5, z16, j16, j17, false, "");
    }

    public LocalUsageInfo(Parcel parcel, g6 g6Var) {
        this.f71959i = "";
        this.f71967t = "";
        this.f71954d = parcel.readString();
        this.f71955e = parcel.readString();
        this.f71956f = parcel.readInt();
        this.f71957g = parcel.readInt();
        this.f71958h = parcel.readString();
        this.f71959i = parcel.readString();
        this.f71960m = parcel.readString();
        this.f71961n = parcel.readString();
        this.f71962o = parcel.readByte() > 0;
        this.f71963p = parcel.readLong();
        this.f71964q = parcel.readLong();
        this.f71965r = parcel.readByte() > 0;
        this.f71966s = parcel.readString();
        this.f71967t = parcel.readString();
        this.f71968u = (AppBrandCommUseInfo) parcel.readParcelable(AppBrandCommUseInfo.class.getClassLoader());
    }
}
