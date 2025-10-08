package com.tencent.mm.plugin.appbrand.ui.banner;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
final class BannerModel implements Parcelable {
    public static final Parcelable.Creator<BannerModel> CREATOR = new h();

    /* renamed from: d */
    public String f84363d;

    /* renamed from: e */
    public int f84364e;

    /* renamed from: f */
    public String f84365f;

    /* renamed from: g */
    public String f84366g;

    /* renamed from: h */
    public String f84367h;

    public BannerModel(Parcel parcel, h hVar) {
        this.f84363d = parcel.readString();
        this.f84364e = parcel.readInt();
        this.f84365f = parcel.readString();
        this.f84366g = parcel.readString();
        this.f84367h = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f84363d);
        parcel.writeInt(this.f84364e);
        parcel.writeString(this.f84365f);
        parcel.writeString(this.f84366g);
        parcel.writeString(this.f84367h);
    }
}
