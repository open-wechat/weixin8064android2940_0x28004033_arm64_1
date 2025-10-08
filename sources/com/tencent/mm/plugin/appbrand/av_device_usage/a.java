package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AVDeviceUsageClientService$MarkInUseParams(ParcelableAVDeviceUsageScene.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AVDeviceUsageClientService$MarkInUseParams[i16];
    }
}
