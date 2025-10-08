package com.tencent.mm.plugin.multitask;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class t0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        return new MultiTaskListParcel(in6);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MultiTaskListParcel[i16];
    }
}
