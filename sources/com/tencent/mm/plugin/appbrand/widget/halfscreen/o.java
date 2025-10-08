package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new HalfScreenManger$UpdateHistoryListData(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HalfScreenManger$UpdateHistoryListData[i16];
    }
}
