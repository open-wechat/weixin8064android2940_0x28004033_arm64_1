package com.tencent.luggage.sdk.launching;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new OnWXAppResultXPCWrapper(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OnWXAppResultXPCWrapper[i16];
    }
}
