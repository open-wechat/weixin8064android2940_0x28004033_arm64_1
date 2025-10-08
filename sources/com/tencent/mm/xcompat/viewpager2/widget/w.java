package com.tencent.mm.xcompat.viewpager2.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.xcompat.viewpager2.widget.ViewPager2;

/* loaded from: classes12.dex */
public class w implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ViewPager2.SavedState(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ViewPager2.SavedState[i16];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new ViewPager2.SavedState(parcel, classLoader);
    }
}
