package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.h5;
import java.util.List;

/* loaded from: classes8.dex */
public final class WxaProfileAttributes implements Parcelable {
    public static final Parcelable.Creator<WxaProfileAttributes> CREATOR = new h5();
    public final String A;

    /* renamed from: d, reason: collision with root package name */
    public String f73075d;

    /* renamed from: e, reason: collision with root package name */
    public String f73076e;

    /* renamed from: f, reason: collision with root package name */
    public String f73077f;

    /* renamed from: g, reason: collision with root package name */
    public String f73078g;

    /* renamed from: h, reason: collision with root package name */
    public String f73079h;

    /* renamed from: i, reason: collision with root package name */
    public List f73080i;

    /* renamed from: m, reason: collision with root package name */
    public int f73081m;

    /* renamed from: n, reason: collision with root package name */
    public final int f73082n;

    /* renamed from: o, reason: collision with root package name */
    public int f73083o;

    /* renamed from: p, reason: collision with root package name */
    public int f73084p;

    /* renamed from: q, reason: collision with root package name */
    public int f73085q;

    /* renamed from: r, reason: collision with root package name */
    public int f73086r;

    /* renamed from: s, reason: collision with root package name */
    public int f73087s;

    /* renamed from: t, reason: collision with root package name */
    public String f73088t;

    /* renamed from: u, reason: collision with root package name */
    public String f73089u;

    /* renamed from: v, reason: collision with root package name */
    public String f73090v;

    /* renamed from: w, reason: collision with root package name */
    public String f73091w;

    /* renamed from: x, reason: collision with root package name */
    public int f73092x;

    /* renamed from: y, reason: collision with root package name */
    public int f73093y;

    /* renamed from: z, reason: collision with root package name */
    public int f73094z;

    public WxaProfileAttributes(Parcel parcel) {
        this.A = null;
        this.f73075d = parcel.readString();
        this.f73076e = parcel.readString();
        this.f73077f = parcel.readString();
        this.f73078g = parcel.readString();
        this.f73079h = parcel.readString();
        this.f73080i = parcel.createTypedArrayList(WxaAttributes$WxaEntryInfo.CREATOR);
        this.f73081m = parcel.readInt();
        this.f73082n = parcel.readInt();
        this.f73083o = parcel.readInt();
        this.f73085q = parcel.readInt();
        this.f73086r = parcel.readInt();
        this.f73087s = parcel.readInt();
        this.f73088t = parcel.readString();
        this.f73089u = parcel.readString();
        this.f73090v = parcel.readString();
        this.f73091w = parcel.readString();
        this.f73092x = parcel.readInt();
        this.f73093y = parcel.readInt();
        this.A = parcel.readString();
        this.f73094z = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73075d);
        parcel.writeString(this.f73076e);
        parcel.writeString(this.f73077f);
        parcel.writeString(this.f73078g);
        parcel.writeString(this.f73079h);
        parcel.writeTypedList(this.f73080i);
        parcel.writeInt(this.f73081m);
        parcel.writeInt(this.f73082n);
        parcel.writeInt(this.f73083o);
        parcel.writeInt(this.f73085q);
        parcel.writeInt(this.f73086r);
        parcel.writeInt(this.f73087s);
        parcel.writeString(this.f73088t);
        parcel.writeString(this.f73089u);
        parcel.writeString(this.f73090v);
        parcel.writeString(this.f73091w);
        parcel.writeInt(this.f73092x);
        parcel.writeInt(this.f73093y);
        parcel.writeString(this.A);
        parcel.writeInt(this.f73094z);
    }

    public WxaProfileAttributes() {
        this.A = null;
    }
}
