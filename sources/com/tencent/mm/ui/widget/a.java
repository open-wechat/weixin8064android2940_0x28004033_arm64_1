package com.tencent.mm.ui.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes12.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MMPinProgressBtn.SavedState(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MMPinProgressBtn.SavedState[i16];
    }
}
