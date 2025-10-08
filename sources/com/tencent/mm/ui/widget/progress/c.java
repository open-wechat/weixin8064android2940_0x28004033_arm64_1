package com.tencent.mm.ui.widget.progress;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ui.widget.progress.MMProgressWheel;

/* loaded from: classes12.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new MMProgressWheel.WheelSavedState(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MMProgressWheel.WheelSavedState[i16];
    }
}
