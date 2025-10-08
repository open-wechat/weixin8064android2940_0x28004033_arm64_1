package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class g1 implements Parcelable.Creator {
    public g1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new ReserveChannelsLiveResult(parcel.readByte() != 0, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ReserveChannelsLiveResult[i16];
    }
}
