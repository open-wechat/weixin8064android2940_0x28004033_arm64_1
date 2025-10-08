package com.tencent.mm.plugin.appbrand.task;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class n1 implements Parcelable.Creator {
    public n1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new LaunchInBackgroundGuard$StartActivityRequest(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LaunchInBackgroundGuard$StartActivityRequest[i16];
    }
}
