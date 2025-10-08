package com.tencent.mm.plugin.game.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class s2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new LocalJumpInfo(parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : WeAppJumpInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? LocalHalfScreen.CREATOR.createFromParcel(parcel) : null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LocalJumpInfo[i16];
    }
}
