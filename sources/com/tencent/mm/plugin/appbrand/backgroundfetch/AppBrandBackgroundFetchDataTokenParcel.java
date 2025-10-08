package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class AppBrandBackgroundFetchDataTokenParcel implements Parcelable {
    public static final Parcelable.Creator<AppBrandBackgroundFetchDataTokenParcel> CREATOR = new z();

    /* renamed from: d */
    public String f72378d;

    /* renamed from: e */
    public String f72379e;

    public AppBrandBackgroundFetchDataTokenParcel(Parcel parcel) {
        this.f72378d = parcel.readString();
        this.f72379e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72378d);
        parcel.writeString(this.f72379e);
    }
}
