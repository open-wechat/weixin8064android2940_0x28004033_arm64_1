package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class AppBrandLocationInfo implements Parcelable {
    public static final Parcelable.Creator<AppBrandLocationInfo> CREATOR = new b2();

    /* renamed from: d */
    public double f71940d;

    /* renamed from: e */
    public double f71941e;

    /* renamed from: f */
    public int f71942f;

    /* renamed from: g */
    public double f71943g;

    /* renamed from: h */
    public double f71944h;

    /* renamed from: i */
    public double f71945i;

    /* renamed from: m */
    public long f71946m;

    public AppBrandLocationInfo() {
        this.f71940d = 0.0d;
        this.f71941e = 0.0d;
        this.f71942f = 0;
        this.f71943g = 0.0d;
        this.f71944h = 0.0d;
        this.f71945i = 0.0d;
        this.f71946m = 0L;
    }

    public boolean a() {
        return this.f71946m > 0 && System.currentTimeMillis() - this.f71946m < 600000;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeDouble(this.f71940d);
        parcel.writeDouble(this.f71941e);
        parcel.writeInt(this.f71942f);
        parcel.writeDouble(this.f71943g);
        parcel.writeDouble(this.f71944h);
        parcel.writeDouble(this.f71945i);
        parcel.writeLong(this.f71946m);
    }

    public AppBrandLocationInfo(Parcel parcel) {
        this.f71940d = 0.0d;
        this.f71941e = 0.0d;
        this.f71942f = 0;
        this.f71943g = 0.0d;
        this.f71944h = 0.0d;
        this.f71945i = 0.0d;
        this.f71946m = 0L;
        this.f71940d = parcel.readDouble();
        this.f71941e = parcel.readDouble();
        this.f71942f = parcel.readInt();
        this.f71943g = parcel.readDouble();
        this.f71944h = parcel.readDouble();
        this.f71945i = parcel.readDouble();
        this.f71946m = parcel.readLong();
    }
}
