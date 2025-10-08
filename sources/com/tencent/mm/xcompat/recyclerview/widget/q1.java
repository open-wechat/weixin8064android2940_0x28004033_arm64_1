package com.tencent.mm.xcompat.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;

/* loaded from: classes12.dex */
public class q1 implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.ClassLoaderCreator
    public Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return new RecyclerView.SavedState(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RecyclerView.SavedState[i16];
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new RecyclerView.SavedState(parcel, null);
    }
}
