package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.o4;

/* loaded from: classes8.dex */
public final class WxaAttributes$HalfPage implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$HalfPage> CREATOR = new o4();

    /* renamed from: d */
    public String f72981d;

    public WxaAttributes$HalfPage(Parcel parcel) {
        this.f72981d = "default";
        this.f72981d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72981d);
    }

    public WxaAttributes$HalfPage() {
        this.f72981d = "default";
    }
}
