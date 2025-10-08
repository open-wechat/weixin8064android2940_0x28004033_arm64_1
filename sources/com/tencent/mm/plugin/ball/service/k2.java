package com.tencent.mm.plugin.ball.service;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public class k2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new FloatBallServiceProxy$FloatBallInfoEventReceiverParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new FloatBallServiceProxy$FloatBallInfoEventReceiverParcel[i16];
    }
}
