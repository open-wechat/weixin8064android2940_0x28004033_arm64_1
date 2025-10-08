package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
class AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged implements Parcelable {
    public static final Parcelable.Creator<AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged> CREATOR = new s();

    /* renamed from: d */
    public final String f72513d;

    /* renamed from: e */
    public final boolean f72514e;

    public AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged(String str, boolean z16) {
        this.f72513d = str;
        this.f72514e = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72513d);
        parcel.writeByte(this.f72514e ? (byte) 1 : (byte) 0);
    }

    public AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged(Parcel parcel) {
        this.f72513d = parcel.readString();
        this.f72514e = parcel.readByte() != 0;
    }
}
