package com.tencent.mm.plugin.appbrand.appstorage;

import android.os.Parcel;
import android.os.Parcelable;

@Deprecated
/* loaded from: classes8.dex */
public class AppBrandLocalVideoObject extends AppBrandLocalMediaObject {
    public static final Parcelable.Creator<AppBrandLocalVideoObject> CREATOR = new y();

    /* renamed from: n, reason: collision with root package name */
    public int f71710n;

    /* renamed from: o, reason: collision with root package name */
    public long f71711o;

    /* renamed from: p, reason: collision with root package name */
    public int f71712p;

    /* renamed from: q, reason: collision with root package name */
    public int f71713q;

    public /* synthetic */ AppBrandLocalVideoObject(Parcel parcel, y yVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject
    public String toString() {
        return "AppBrandLocalVideoObject{duration=" + this.f71710n + ", size=" + this.f71711o + ", width=" + this.f71712p + ", height=" + this.f71713q + '}';
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f71710n);
        parcel.writeLong(this.f71711o);
        parcel.writeInt(this.f71712p);
        parcel.writeInt(this.f71713q);
    }

    public AppBrandLocalVideoObject() {
    }

    private AppBrandLocalVideoObject(Parcel parcel) {
        super(parcel);
        this.f71710n = parcel.readInt();
        this.f71711o = parcel.readLong();
        this.f71712p = parcel.readInt();
        this.f71713q = parcel.readInt();
    }
}
