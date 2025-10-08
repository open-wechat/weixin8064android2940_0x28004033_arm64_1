package com.tencent.mm.ui.base.preference;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class p0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new Preference.BaseSavedState(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new Preference.BaseSavedState[i16];
    }
}
