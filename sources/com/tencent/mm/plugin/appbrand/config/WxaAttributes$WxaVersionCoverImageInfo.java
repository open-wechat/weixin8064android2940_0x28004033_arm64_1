package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.x4;

/* loaded from: classes8.dex */
public final class WxaAttributes$WxaVersionCoverImageInfo implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$WxaVersionCoverImageInfo> CREATOR = new x4();

    /* renamed from: d */
    public String f73021d;

    /* renamed from: e */
    public String f73022e;

    public WxaAttributes$WxaVersionCoverImageInfo(Parcel parcel) {
        this.f73021d = parcel.readString();
        this.f73022e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73021d);
        parcel.writeString(this.f73022e);
    }
}
