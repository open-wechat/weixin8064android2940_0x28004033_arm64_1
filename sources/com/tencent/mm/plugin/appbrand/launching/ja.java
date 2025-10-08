package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class ja implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs[i16];
    }
}
