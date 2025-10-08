package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new OpenBusinessViewUtil$BusinessAppInfoParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OpenBusinessViewUtil$BusinessAppInfoParcel[i16];
    }
}
