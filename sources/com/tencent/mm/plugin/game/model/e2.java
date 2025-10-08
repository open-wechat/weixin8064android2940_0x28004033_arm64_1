package com.tencent.mm.plugin.game.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class e2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GameTabData(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameTabData[i16];
    }
}
