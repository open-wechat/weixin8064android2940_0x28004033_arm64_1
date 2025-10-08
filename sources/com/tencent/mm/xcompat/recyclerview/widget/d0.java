package com.tencent.mm.xcompat.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes14.dex */
public class d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new LinearLayoutManager$SavedState(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LinearLayoutManager$SavedState[i16];
    }
}
