package com.tencent.mm.plugin.appbrand.networking;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandWeakNetReceiver$WeakNetNotifyMessage(parcel.readString(), parcel.readInt() != 0, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandWeakNetReceiver$WeakNetNotifyMessage[i16];
    }
}
