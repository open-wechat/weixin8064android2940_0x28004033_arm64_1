package com.tencent.mm.plugin.appbrand.jsapi.openvoice;

import android.os.Parcel;
import android.os.Parcelable;
import i61.a;

/* loaded from: classes8.dex */
public class AppBrandVoIP1v1FloatBallEvent implements Parcelable {
    public static final Parcelable.Creator<AppBrandVoIP1v1FloatBallEvent> CREATOR = new a();

    /* renamed from: d */
    public int f77607d;

    public AppBrandVoIP1v1FloatBallEvent() {
        this.f77607d = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f77607d);
    }

    public AppBrandVoIP1v1FloatBallEvent(Parcel parcel) {
        this.f77607d = 0;
        this.f77607d = parcel.readInt();
    }
}
