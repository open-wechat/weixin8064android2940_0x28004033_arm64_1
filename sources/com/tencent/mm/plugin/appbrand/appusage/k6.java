package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class k6 implements Parcelable.Creator {
    public k6(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        int i17 = parcel.readInt();
        return new QueryParams(i16, i17 == 1 ? x5.ASC : i17 == 0 ? x5.DESC : null, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new QueryParams[i16];
    }
}
