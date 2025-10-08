package com.tencent.mm.plugin.appbrand.appstorage;

import android.os.Parcel;
import android.os.Parcelable;

@Deprecated
/* loaded from: classes8.dex */
public class AppBrandLocalMediaObject implements Parcelable, s1 {
    public static final Parcelable.Creator<AppBrandLocalMediaObject> CREATOR = new t();

    /* renamed from: d */
    public String f71700d;

    /* renamed from: e */
    public String f71701e;

    /* renamed from: f */
    public String f71702f;

    /* renamed from: g */
    public String f71703g;

    /* renamed from: h */
    public boolean f71704h;

    /* renamed from: i */
    public long f71705i;

    /* renamed from: m */
    public long f71706m;

    public AppBrandLocalMediaObject() {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.s1
    public String a() {
        return this.f71700d;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.s1
    public long b() {
        return this.f71705i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.s1
    public long lastModified() {
        return this.f71706m;
    }

    public String toString() {
        return "AppBrandLocalMediaObject{localId='" + this.f71700d + "', fileFullPath='" + this.f71701e + "', mimeType='" + this.f71702f + "', fileExt='" + this.f71703g + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f71700d);
        parcel.writeString(this.f71701e);
        parcel.writeString(this.f71702f);
        parcel.writeString(this.f71703g);
        parcel.writeByte(this.f71704h ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f71705i);
        parcel.writeLong(this.f71706m);
    }

    public AppBrandLocalMediaObject(Parcel parcel) {
        this.f71700d = parcel.readString();
        this.f71701e = parcel.readString();
        this.f71702f = parcel.readString();
        this.f71703g = parcel.readString();
        this.f71704h = parcel.readByte() != 0;
        this.f71705i = parcel.readLong();
        this.f71706m = parcel.readLong();
    }
}
