package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
class AppBrandBackgroundFetchDataStorageIPC$WxappParams implements Parcelable {
    public static final Parcelable.Creator<AppBrandBackgroundFetchDataStorageIPC$WxappParams> CREATOR = new r();

    /* renamed from: d */
    public final String f72370d;

    /* renamed from: e */
    public final int f72371e;

    /* renamed from: f */
    public final String f72372f;

    /* renamed from: g */
    public final String f72373g;

    /* renamed from: h */
    public final String f72374h;

    /* renamed from: i */
    public final int f72375i;

    /* renamed from: m */
    public final long f72376m;

    /* renamed from: n */
    public final int f72377n;

    public AppBrandBackgroundFetchDataStorageIPC$WxappParams(String str, int i16, String str2, String str3, String str4, int i17, long j16, int i18) {
        this.f72370d = str;
        this.f72371e = i16;
        this.f72372f = str2;
        this.f72373g = str3;
        this.f72374h = str4;
        this.f72375i = i17;
        this.f72376m = j16;
        this.f72377n = i18;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72370d);
        parcel.writeInt(this.f72371e);
        parcel.writeString(this.f72372f);
        parcel.writeString(this.f72373g);
        parcel.writeString(this.f72374h);
        parcel.writeInt(this.f72375i);
        parcel.writeLong(this.f72376m);
        parcel.writeInt(this.f72377n);
    }

    public AppBrandBackgroundFetchDataStorageIPC$WxappParams(Parcel parcel) {
        this.f72370d = parcel.readString();
        this.f72371e = parcel.readInt();
        this.f72372f = parcel.readString();
        this.f72373g = parcel.readString();
        this.f72374h = parcel.readString();
        this.f72375i = parcel.readInt();
        this.f72376m = parcel.readLong();
        this.f72377n = parcel.readInt();
    }
}
