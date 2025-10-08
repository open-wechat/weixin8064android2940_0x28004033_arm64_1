package com.tencent.mm.plugin.appbrand.xweb_ext.video;

import android.os.Parcel;
import android.os.Parcelable;
import bf1.d;

/* loaded from: classes7.dex */
public class AppBrandWeishiVideoOperation implements Parcelable {
    public static final Parcelable.Creator<AppBrandWeishiVideoOperation> CREATOR = new d();

    /* renamed from: d, reason: collision with root package name */
    public final String f86891d;

    /* renamed from: e, reason: collision with root package name */
    public final long f86892e;

    /* renamed from: f, reason: collision with root package name */
    public final long f86893f;

    public AppBrandWeishiVideoOperation(String str, long j16, long j17) {
        this.f86891d = str;
        this.f86892e = j16;
        this.f86893f = j17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f86891d);
        parcel.writeLong(this.f86892e);
        parcel.writeLong(this.f86893f);
    }

    public AppBrandWeishiVideoOperation(Parcel parcel) {
        this.f86891d = parcel.readString();
        this.f86892e = parcel.readLong();
        this.f86893f = parcel.readLong();
    }
}
