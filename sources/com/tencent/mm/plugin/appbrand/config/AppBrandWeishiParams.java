package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.r0;

/* loaded from: classes7.dex */
public class AppBrandWeishiParams implements Parcelable {
    public static final Parcelable.Creator<AppBrandWeishiParams> CREATOR = new r0();

    /* renamed from: d */
    public int f72923d;

    /* renamed from: e */
    public String f72924e;

    /* renamed from: f */
    public String f72925f;

    /* renamed from: g */
    public String f72926g;

    /* renamed from: h */
    public String f72927h;

    /* renamed from: i */
    public String f72928i;

    /* renamed from: m */
    public String f72929m;

    public AppBrandWeishiParams(Parcel parcel) {
        a(parcel);
    }

    public void a(Parcel parcel) {
        this.f72923d = parcel.readInt();
        this.f72924e = parcel.readString();
        this.f72925f = parcel.readString();
        this.f72926g = parcel.readString();
        this.f72927h = parcel.readString();
        this.f72928i = parcel.readString();
        this.f72929m = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AppBrandWeishiParams{fromOpenSdk=" + this.f72923d + ", thumbUrl='" + this.f72924e + "', thumbFullPath='" + this.f72925f + "', msgImgPath='" + this.f72926g + "', appId='" + this.f72927h + "', appName='" + this.f72928i + "', sourceUserName='" + this.f72929m + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f72923d);
        parcel.writeString(this.f72924e);
        parcel.writeString(this.f72925f);
        parcel.writeString(this.f72926g);
        parcel.writeString(this.f72927h);
        parcel.writeString(this.f72928i);
        parcel.writeString(this.f72929m);
    }
}
