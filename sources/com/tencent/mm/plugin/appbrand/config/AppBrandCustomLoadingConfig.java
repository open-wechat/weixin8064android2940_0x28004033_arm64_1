package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.v;

/* loaded from: classes8.dex */
public class AppBrandCustomLoadingConfig implements Parcelable {
    public static final Parcelable.Creator<AppBrandCustomLoadingConfig> CREATOR = new v();

    /* renamed from: d */
    public String f72775d;

    /* renamed from: e */
    public String f72776e;

    public AppBrandCustomLoadingConfig(Parcel parcel) {
        this.f72775d = parcel.readString();
        this.f72776e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72775d);
        parcel.writeString(this.f72776e);
    }
}
