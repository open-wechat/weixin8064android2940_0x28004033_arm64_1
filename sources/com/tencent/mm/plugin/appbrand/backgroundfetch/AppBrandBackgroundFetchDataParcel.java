package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class AppBrandBackgroundFetchDataParcel implements Parcelable {
    public static final Parcelable.Creator<AppBrandBackgroundFetchDataParcel> CREATOR = new i();

    /* renamed from: d */
    public String f72360d;

    /* renamed from: e */
    public int f72361e;

    /* renamed from: f */
    public String f72362f;

    /* renamed from: g */
    public String f72363g;

    /* renamed from: h */
    public String f72364h;

    /* renamed from: i */
    public int f72365i;

    /* renamed from: m */
    public long f72366m;

    /* renamed from: n */
    public int f72367n;

    public AppBrandBackgroundFetchDataParcel(Parcel parcel) {
        this.f72360d = parcel.readString();
        this.f72361e = parcel.readInt();
        this.f72362f = parcel.readString();
        this.f72363g = parcel.readString();
        this.f72364h = parcel.readString();
        this.f72365i = parcel.readInt();
        this.f72366m = parcel.readLong();
        this.f72367n = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72360d);
        parcel.writeInt(this.f72361e);
        parcel.writeString(this.f72362f);
        parcel.writeString(this.f72363g);
        parcel.writeString(this.f72364h);
        parcel.writeInt(this.f72365i);
        parcel.writeLong(this.f72366m);
        parcel.writeInt(this.f72367n);
    }
}
