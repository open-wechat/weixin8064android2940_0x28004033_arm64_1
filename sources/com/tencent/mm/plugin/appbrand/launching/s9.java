package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class s9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        String string = source.readString();
        kotlin.jvm.internal.o.d(string);
        return new ModularizingPkgBatchLoadTransaction$IPCCallModuleItem(string, com.tencent.luggage.sdk.launching.k.a(source));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ModularizingPkgBatchLoadTransaction$IPCCallModuleItem[i16];
    }
}
