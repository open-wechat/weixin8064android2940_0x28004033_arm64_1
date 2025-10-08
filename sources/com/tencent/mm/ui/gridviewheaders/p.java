package com.tencent.mm.ui.gridviewheaders;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ui.gridviewheaders.GridHeadersGridView;

/* loaded from: classes10.dex */
public class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new GridHeadersGridView.SavedState(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GridHeadersGridView.SavedState[i16];
    }
}
