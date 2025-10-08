package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public class w0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SampleTask2();
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SampleTask2[i16];
    }
}
