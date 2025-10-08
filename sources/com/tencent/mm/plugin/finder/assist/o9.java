package com.tencent.mm.plugin.finder.assist;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public final class o9 implements Parcelable.Creator {
    public o9(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        SearchFinderViewEventNotifier$OnSearchFinderViewInfo searchFinderViewEventNotifier$OnSearchFinderViewInfo = new SearchFinderViewEventNotifier$OnSearchFinderViewInfo();
        searchFinderViewEventNotifier$OnSearchFinderViewInfo.f96503d = parcel.readString();
        searchFinderViewEventNotifier$OnSearchFinderViewInfo.f96504e = parcel.readString();
        return searchFinderViewEventNotifier$OnSearchFinderViewInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SearchFinderViewEventNotifier$OnSearchFinderViewInfo[i16];
    }
}
