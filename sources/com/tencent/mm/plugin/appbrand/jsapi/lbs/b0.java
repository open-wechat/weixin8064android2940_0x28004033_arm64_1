package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class b0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiGetLastLocationCacheWC$LocationData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiGetLastLocationCacheWC$LocationData[i16];
    }
}
