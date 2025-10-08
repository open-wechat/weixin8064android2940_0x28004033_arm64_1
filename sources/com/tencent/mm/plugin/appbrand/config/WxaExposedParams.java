package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import h21.e5;
import h21.f5;

/* loaded from: classes8.dex */
public class WxaExposedParams implements Parcelable {
    public static final Parcelable.Creator<WxaExposedParams> CREATOR = new e5();

    /* renamed from: d, reason: collision with root package name */
    public final String f73056d;

    /* renamed from: e, reason: collision with root package name */
    public final String f73057e;

    /* renamed from: f, reason: collision with root package name */
    public final String f73058f;

    /* renamed from: g, reason: collision with root package name */
    public final String f73059g;

    /* renamed from: h, reason: collision with root package name */
    public String f73060h;

    /* renamed from: i, reason: collision with root package name */
    public final String f73061i;

    /* renamed from: m, reason: collision with root package name */
    public final int f73062m;

    /* renamed from: n, reason: collision with root package name */
    public final int f73063n;

    /* renamed from: o, reason: collision with root package name */
    public final String f73064o;

    /* renamed from: p, reason: collision with root package name */
    public final int f73065p;

    /* renamed from: q, reason: collision with root package name */
    public final String f73066q;

    /* renamed from: r, reason: collision with root package name */
    public final String f73067r;

    /* renamed from: s, reason: collision with root package name */
    public final String f73068s;

    /* renamed from: t, reason: collision with root package name */
    public final String f73069t;

    /* renamed from: u, reason: collision with root package name */
    public final String f73070u;

    /* renamed from: v, reason: collision with root package name */
    public final String f73071v;

    /* renamed from: w, reason: collision with root package name */
    public final String f73072w;

    /* renamed from: x, reason: collision with root package name */
    public final String f73073x;

    /* renamed from: y, reason: collision with root package name */
    public final String f73074y;

    public WxaExposedParams(f5 f5Var, e5 e5Var) {
        this.f73057e = "";
        this.f73058f = "";
        this.f73056d = f5Var.f258179a;
        this.f73057e = f5Var.f258180b;
        this.f73058f = f5Var.f258181c;
        this.f73059g = f5Var.f258182d;
        this.f73060h = f5Var.f258183e;
        this.f73061i = f5Var.f258184f;
        this.f73062m = f5Var.f258186h;
        this.f73063n = f5Var.f258185g;
        this.f73064o = f5Var.f258187i;
        this.f73065p = f5Var.f258188j;
        this.f73066q = f5Var.f258189k;
        this.f73067r = f5Var.f258190l;
        this.f73068s = f5Var.f258191m;
        this.f73069t = f5Var.f258192n;
        this.f73070u = f5Var.f258193o;
        this.f73071v = f5Var.f258194p;
        String str = f5Var.f258195q;
        boolean z16 = x8.f182599a;
        this.f73072w = str == null ? "" : str;
        String str2 = f5Var.f258196r;
        this.f73073x = str2 != null ? str2 : "";
        this.f73074y = f5Var.f258197s;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "WxaExposedParams{appId='" + this.f73056d + "', username='" + this.f73059g + "', nickname='" + this.f73060h + "', iconUrl='" + this.f73061i + "', pkgDebugType=" + this.f73062m + ", pkgVersion=" + this.f73063n + ", pkgMD5='" + this.f73064o + "', from=" + this.f73065p + ", pageId='" + this.f73066q + "', errorUrl='" + this.f73067r + "', screenshotLocalId='" + this.f73068s + "', sessionId='" + this.f73069t + "', businessAppId='" + this.f73070u + "', msgId='" + this.f73071v + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73056d);
        parcel.writeString(this.f73057e);
        parcel.writeString(this.f73058f);
        parcel.writeString(this.f73059g);
        parcel.writeString(this.f73060h);
        parcel.writeString(this.f73061i);
        parcel.writeInt(this.f73062m);
        parcel.writeInt(this.f73063n);
        parcel.writeString(this.f73064o);
        parcel.writeInt(this.f73065p);
        parcel.writeString(this.f73066q);
        parcel.writeString(this.f73067r);
        parcel.writeString(this.f73068s);
        parcel.writeString(this.f73069t);
        parcel.writeString(this.f73070u);
        parcel.writeString(this.f73071v);
        parcel.writeString(this.f73072w);
        parcel.writeString(this.f73073x);
        parcel.writeString(this.f73074y);
    }

    public WxaExposedParams(Parcel parcel) {
        this.f73057e = "";
        this.f73058f = "";
        this.f73056d = parcel.readString();
        this.f73057e = parcel.readString();
        this.f73058f = parcel.readString();
        this.f73059g = parcel.readString();
        this.f73060h = parcel.readString();
        this.f73061i = parcel.readString();
        this.f73062m = parcel.readInt();
        this.f73063n = parcel.readInt();
        this.f73064o = parcel.readString();
        this.f73065p = parcel.readInt();
        this.f73066q = parcel.readString();
        this.f73067r = parcel.readString();
        this.f73068s = parcel.readString();
        this.f73069t = parcel.readString();
        this.f73070u = parcel.readString();
        this.f73071v = parcel.readString();
        this.f73072w = parcel.readString();
        this.f73073x = parcel.readString();
        this.f73074y = parcel.readString();
    }
}
