package com.tencent.mm.plugin.appbrand.floatball;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest[i16];
    }
}
