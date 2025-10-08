package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
class JsApiGetLastLocationCacheWC$LocationData implements Parcelable {
    public static final Parcelable.Creator<JsApiGetLastLocationCacheWC$LocationData> CREATOR = new b0();

    /* renamed from: d */
    public double f76602d;

    /* renamed from: e */
    public double f76603e;

    public JsApiGetLastLocationCacheWC$LocationData() {
        this.f76602d = 0.0d;
        this.f76603e = 0.0d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeDouble(this.f76602d);
        parcel.writeDouble(this.f76603e);
    }

    public JsApiGetLastLocationCacheWC$LocationData(Parcel parcel) {
        this.f76602d = 0.0d;
        this.f76603e = 0.0d;
        this.f76602d = parcel.readDouble();
        this.f76603e = parcel.readDouble();
    }
}
