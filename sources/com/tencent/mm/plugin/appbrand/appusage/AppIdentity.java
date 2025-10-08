package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class AppIdentity implements Parcelable {
    public static final Parcelable.Creator<AppIdentity> CREATOR = new g3();

    /* renamed from: d */
    public final String f71952d;

    /* renamed from: e */
    public final int f71953e;

    public AppIdentity(String str, int i16) {
        this.f71952d = str;
        this.f71953e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f71952d);
        parcel.writeInt(this.f71953e);
    }

    public AppIdentity(Parcel parcel) {
        this.f71952d = parcel.readString();
        this.f71953e = parcel.readInt();
    }
}
