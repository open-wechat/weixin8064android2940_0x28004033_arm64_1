package com.tencent.mm.plugin.downloader.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new CloudGameAppInfoWrapper(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), CloudGameAppInfo.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CloudGameAppInfoWrapper[i16];
    }
}
