package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.v4;

/* loaded from: classes7.dex */
public final class WxaAttributes$WxaEntryInfo implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$WxaEntryInfo> CREATOR = new v4();

    /* renamed from: d */
    public String f73008d;

    /* renamed from: e */
    public String f73009e;

    /* renamed from: f */
    public String f73010f;

    /* renamed from: g */
    public String f73011g;

    public WxaAttributes$WxaEntryInfo(Parcel parcel) {
        this.f73008d = parcel.readString();
        this.f73009e = parcel.readString();
        this.f73010f = parcel.readString();
        this.f73011g = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73008d);
        parcel.writeString(this.f73009e);
        parcel.writeString(this.f73010f);
        parcel.writeString(this.f73011g);
    }
}
