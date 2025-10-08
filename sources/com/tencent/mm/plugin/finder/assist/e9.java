package com.tencent.mm.plugin.finder.assist;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes15.dex */
public final class e9 implements Parcelable.Creator {
    public e9(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        LocalFinderAtContactParcel localFinderAtContactParcel = new LocalFinderAtContactParcel();
        localFinderAtContactParcel.f96496d = parcel.readString();
        localFinderAtContactParcel.f96497e = parcel.readString();
        localFinderAtContactParcel.f96498f = parcel.readString();
        localFinderAtContactParcel.f96499g = parcel.createByteArray();
        localFinderAtContactParcel.f96500h = parcel.readLong();
        localFinderAtContactParcel.f96501i = parcel.readInt();
        localFinderAtContactParcel.f96502m = parcel.readInt();
        return localFinderAtContactParcel;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LocalFinderAtContactParcel[i16];
    }
}
