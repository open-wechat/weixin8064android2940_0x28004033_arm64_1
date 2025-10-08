package com.tencent.mm.plugin.finder.feed.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class n5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new FinderParcelTopicInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new FinderParcelTopicInfo[i16];
    }
}
