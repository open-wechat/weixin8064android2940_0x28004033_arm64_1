package com.tencent.mm.plugin.voip.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public class h2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new VoipScoreState(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new VoipScoreState[i16];
    }
}
