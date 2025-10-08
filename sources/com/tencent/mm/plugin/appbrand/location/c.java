package com.tencent.mm.plugin.appbrand.location;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandLocationReport$LocationInfoData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandLocationReport$LocationInfoData[i16];
    }
}
