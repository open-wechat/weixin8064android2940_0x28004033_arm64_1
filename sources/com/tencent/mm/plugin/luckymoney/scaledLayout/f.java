package com.tencent.mm.plugin.luckymoney.scaledLayout;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.luckymoney.scaledLayout.ViewPagerLayoutManager;

/* loaded from: classes13.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ViewPagerLayoutManager.SavedState(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ViewPagerLayoutManager.SavedState[i16];
    }
}
