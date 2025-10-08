package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class k2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.readInt();
        return new CollectRuntimeInfoEvent();
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CollectRuntimeInfoEvent[i16];
    }
}
