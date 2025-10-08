package com.google.android.material.bottomnavigation;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new BottomNavigationPresenter$SavedState(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BottomNavigationPresenter$SavedState[i16];
    }
}
