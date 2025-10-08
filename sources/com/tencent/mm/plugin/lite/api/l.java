package com.tencent.mm.plugin.lite.api;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new LiteAppHalfScreenStatusChangeListener(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LiteAppHalfScreenStatusChangeListener[i16];
    }
}
