package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class d7 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ILaunchWxaAppInfoNotify$PluginIpcWrapper(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ILaunchWxaAppInfoNotify$PluginIpcWrapper[i16];
    }
}
