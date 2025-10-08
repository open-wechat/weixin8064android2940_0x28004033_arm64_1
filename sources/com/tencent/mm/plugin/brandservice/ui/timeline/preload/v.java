package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public final class v implements Parcelable.Creator {
    public v(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new IPCHost(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCHost[i16];
    }
}
