package com.tencent.mm.sandbox.monitor;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ErrLog$Error(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ErrLog$Error[i16];
    }
}
