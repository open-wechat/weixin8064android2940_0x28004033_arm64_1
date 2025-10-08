package com.tencent.mm.plugin.game.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class t2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new LocalTabCornerSetting(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : LocalJumpInfo.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LocalTabCornerSetting[i16];
    }
}
