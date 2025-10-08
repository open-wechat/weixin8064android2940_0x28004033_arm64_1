package com.tencent.mm.plugin.appbrand.floatball;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class AppBrandFloatBallHelper$AppBrandContentFloatBallEvent implements Parcelable {
    public static final Parcelable.Creator<AppBrandFloatBallHelper$AppBrandContentFloatBallEvent> CREATOR = new k();

    /* renamed from: d */
    public int f73632d;

    public AppBrandFloatBallHelper$AppBrandContentFloatBallEvent() {
        this.f73632d = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f73632d);
    }

    public AppBrandFloatBallHelper$AppBrandContentFloatBallEvent(Parcel parcel) {
        this.f73632d = 0;
        this.f73632d = parcel.readInt();
    }
}
