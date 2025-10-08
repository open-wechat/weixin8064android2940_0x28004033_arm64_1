package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
class AppBrandBackgroundFetchDataTokenStorageIPC$WxappParams implements Parcelable {
    public static final Parcelable.Creator<AppBrandBackgroundFetchDataTokenStorageIPC$WxappParams> CREATOR = new f0();

    /* renamed from: d */
    public final String f72380d;

    /* renamed from: e */
    public final String f72381e;

    public AppBrandBackgroundFetchDataTokenStorageIPC$WxappParams(String str, String str2) {
        this.f72380d = str;
        this.f72381e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72380d);
        parcel.writeString(this.f72381e);
    }

    public AppBrandBackgroundFetchDataTokenStorageIPC$WxappParams(Parcel parcel) {
        this.f72380d = parcel.readString();
        this.f72381e = parcel.readString();
    }
}
