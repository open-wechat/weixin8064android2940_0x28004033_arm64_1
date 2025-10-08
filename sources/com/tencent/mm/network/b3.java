package com.tencent.mm.network;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class b3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ReqToBufRes(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ReqToBufRes[i16];
    }
}
