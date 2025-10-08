package com.tencent.luggage.sdk.processes;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return LuggageServiceType.valueOf(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LuggageServiceType[i16];
    }
}
