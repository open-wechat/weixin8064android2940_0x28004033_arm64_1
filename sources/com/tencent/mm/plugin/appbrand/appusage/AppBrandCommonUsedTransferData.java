package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class AppBrandCommonUsedTransferData implements Parcelable {
    public static final Parcelable.Creator<AppBrandCommonUsedTransferData> CREATOR = new q0();

    /* renamed from: d, reason: collision with root package name */
    public boolean f71934d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f71935e;

    /* renamed from: f, reason: collision with root package name */
    public String f71936f;

    /* renamed from: g, reason: collision with root package name */
    public String f71937g;

    /* renamed from: h, reason: collision with root package name */
    public String f71938h;

    /* renamed from: i, reason: collision with root package name */
    public AppBrandLocationInfo f71939i;

    public AppBrandCommonUsedTransferData() {
        this.f71934d = false;
        this.f71935e = false;
        this.f71936f = "";
        this.f71937g = "";
        this.f71938h = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f71934d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71935e ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f71936f);
        parcel.writeString(this.f71937g);
        parcel.writeString(this.f71938h);
        parcel.writeParcelable(this.f71939i, i16);
    }

    public AppBrandCommonUsedTransferData(Parcel parcel) {
        this.f71934d = false;
        this.f71935e = false;
        this.f71936f = "";
        this.f71937g = "";
        this.f71938h = "";
        this.f71934d = parcel.readByte() != 0;
        this.f71935e = parcel.readByte() != 0;
        this.f71936f = parcel.readString();
        this.f71937g = parcel.readString();
        this.f71938h = parcel.readString();
        this.f71939i = (AppBrandLocationInfo) parcel.readParcelable(AppBrandLocationInfo.class.getClassLoader());
    }
}
