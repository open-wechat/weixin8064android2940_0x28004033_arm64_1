package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandCgiPrefetchApi$GetPrefetchResultReq(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandCgiPrefetchApi$GetPrefetchResultReq[i16];
    }
}
