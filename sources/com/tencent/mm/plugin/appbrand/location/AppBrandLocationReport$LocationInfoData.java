package com.tencent.mm.plugin.appbrand.location;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class AppBrandLocationReport$LocationInfoData implements Parcelable {
    public static final Parcelable.Creator<AppBrandLocationReport$LocationInfoData> CREATOR = new c();

    /* renamed from: d */
    public String f80590d;

    /* renamed from: e */
    public String f80591e;

    /* renamed from: f */
    public int f80592f;

    /* renamed from: g */
    public double f80593g;

    /* renamed from: h */
    public double f80594h;

    /* renamed from: i */
    public int f80595i;

    /* renamed from: m */
    public double f80596m;

    /* renamed from: n */
    public double f80597n;

    /* renamed from: o */
    public double f80598o;

    /* renamed from: p */
    public long f80599p;

    /* renamed from: q */
    public boolean f80600q;

    public AppBrandLocationReport$LocationInfoData() {
        this.f80590d = "";
        this.f80591e = "";
        this.f80592f = 0;
        this.f80593g = 0.0d;
        this.f80594h = 0.0d;
        this.f80595i = 0;
        this.f80596m = 0.0d;
        this.f80597n = 0.0d;
        this.f80598o = 0.0d;
        this.f80599p = 0L;
        this.f80600q = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f80590d);
        parcel.writeString(this.f80591e);
        parcel.writeInt(this.f80592f);
        parcel.writeDouble(this.f80593g);
        parcel.writeDouble(this.f80594h);
        parcel.writeInt(this.f80595i);
        parcel.writeDouble(this.f80596m);
        parcel.writeDouble(this.f80597n);
        parcel.writeDouble(this.f80598o);
        parcel.writeLong(this.f80599p);
        parcel.writeInt(this.f80600q ? 1 : 0);
    }

    public AppBrandLocationReport$LocationInfoData(Parcel parcel) {
        this.f80590d = "";
        this.f80591e = "";
        this.f80592f = 0;
        this.f80593g = 0.0d;
        this.f80594h = 0.0d;
        this.f80595i = 0;
        this.f80596m = 0.0d;
        this.f80597n = 0.0d;
        this.f80598o = 0.0d;
        this.f80599p = 0L;
        this.f80600q = false;
        this.f80590d = parcel.readString();
        this.f80591e = parcel.readString();
        this.f80592f = parcel.readInt();
        this.f80593g = parcel.readDouble();
        this.f80594h = parcel.readDouble();
        this.f80595i = parcel.readInt();
        this.f80596m = parcel.readDouble();
        this.f80597n = parcel.readDouble();
        this.f80598o = parcel.readDouble();
        this.f80599p = parcel.readLong();
        this.f80600q = parcel.readInt() == 1;
    }
}
