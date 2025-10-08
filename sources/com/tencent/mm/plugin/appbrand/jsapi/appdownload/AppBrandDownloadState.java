package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class AppBrandDownloadState implements Parcelable {
    public static final Parcelable.Creator<AppBrandDownloadState> CREATOR = new a();

    /* renamed from: d */
    public String f74321d;

    /* renamed from: e */
    public long f74322e;

    /* renamed from: f */
    public String f74323f;

    /* renamed from: g */
    public long f74324g;

    /* renamed from: h */
    public long f74325h;

    /* renamed from: i */
    public float f74326i;

    public AppBrandDownloadState(Parcel parcel, a aVar) {
        this.f74321d = parcel.readString();
        this.f74322e = parcel.readLong();
        this.f74323f = parcel.readString();
        this.f74324g = parcel.readLong();
        this.f74325h = parcel.readLong();
        this.f74326i = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74321d);
        parcel.writeLong(this.f74322e);
        parcel.writeString(this.f74323f);
        parcel.writeLong(this.f74324g);
        parcel.writeLong(this.f74325h);
        parcel.writeFloat(this.f74326i);
    }
}
