package com.tencent.luggage.sdk.launching;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new OnWXAppResultXPCMessage(parcel.readInt(), parcel.readInt(), parcel.readParcelable(OnWXAppResultXPCMessage.class.getClassLoader()), parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OnWXAppResultXPCMessage[i16];
    }
}
