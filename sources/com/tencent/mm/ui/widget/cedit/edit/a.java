package com.tencent.mm.ui.widget.cedit.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CustomTextView.SavedState(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CustomTextView.SavedState[i16];
    }
}
