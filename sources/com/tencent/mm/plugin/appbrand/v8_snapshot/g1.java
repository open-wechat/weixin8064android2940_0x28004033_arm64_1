package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class g1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.readInt();
        return new NodeFakePkgInfo();
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NodeFakePkgInfo[i16];
    }
}
