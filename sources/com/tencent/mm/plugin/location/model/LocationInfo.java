package com.tencent.mm.plugin.location.model;

import android.os.Parcel;
import android.os.Parcelable;
import x03.q;

/* loaded from: classes13.dex */
public class LocationInfo implements Parcelable {
    public static final Parcelable.Creator<LocationInfo> CREATOR = new q();

    /* renamed from: d */
    public String f135914d;

    /* renamed from: e */
    public double f135915e;

    /* renamed from: f */
    public double f135916f;

    /* renamed from: g */
    public int f135917g;

    /* renamed from: h */
    public String f135918h;

    /* renamed from: i */
    public String f135919i;

    /* renamed from: m */
    public String f135920m;

    /* renamed from: n */
    public String f135921n;

    /* renamed from: o */
    public int f135922o;

    /* renamed from: p */
    public String f135923p;

    /* renamed from: q */
    public boolean f135924q;

    /* renamed from: r */
    public String f135925r;

    /* renamed from: s */
    public String f135926s;

    /* renamed from: t */
    public String f135927t;

    /* renamed from: u */
    public float f135928u;

    /* renamed from: v */
    public String f135929v;

    /* renamed from: w */
    public String f135930w;

    public LocationInfo() {
        this.f135914d = "";
        this.f135915e = -85.0d;
        this.f135916f = -1000.0d;
        this.f135918h = "";
        this.f135919i = "zh-cn";
        this.f135921n = "";
        this.f135922o = 0;
        this.f135924q = false;
        this.f135925r = "";
        this.f135926s = "";
        this.f135927t = "";
        this.f135928u = 0.0f;
    }

    public boolean a() {
        return (this.f135915e == -85.0d || this.f135916f == -1000.0d) ? false : true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f135915e + " " + this.f135916f + " " + this.f135918h + " " + this.f135920m + "  " + this.f135914d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f135914d);
        parcel.writeDouble(this.f135915e);
        parcel.writeDouble(this.f135916f);
        parcel.writeInt(this.f135917g);
        parcel.writeString(this.f135918h);
        parcel.writeString(this.f135919i);
        parcel.writeString(this.f135920m);
        parcel.writeString(this.f135921n);
        parcel.writeInt(this.f135922o);
        parcel.writeString(this.f135923p);
        parcel.writeInt(this.f135924q ? 1 : 0);
        parcel.writeString(this.f135925r);
        parcel.writeString(this.f135926s);
        parcel.writeString(this.f135927t);
        parcel.writeFloat(this.f135928u);
        parcel.writeString(this.f135929v);
        parcel.writeString(this.f135930w);
    }

    public LocationInfo(boolean z16) {
        this.f135914d = "";
        this.f135915e = -85.0d;
        this.f135916f = -1000.0d;
        this.f135918h = "";
        this.f135919i = "zh-cn";
        this.f135921n = "";
        this.f135922o = 0;
        this.f135924q = false;
        this.f135925r = "";
        this.f135926s = "";
        this.f135927t = "";
        this.f135928u = 0.0f;
        this.f135914d = toString() + " " + System.nanoTime();
        this.f135917g = z16 ? 20 : 15;
    }
}
