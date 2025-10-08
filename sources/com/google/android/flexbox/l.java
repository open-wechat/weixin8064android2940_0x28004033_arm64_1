package com.google.android.flexbox;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.flexbox.FlexboxLayoutManager;

/* loaded from: classes14.dex */
public class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new FlexboxLayoutManager.SavedState(parcel, (h) null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new FlexboxLayoutManager.SavedState[i16];
    }
}
