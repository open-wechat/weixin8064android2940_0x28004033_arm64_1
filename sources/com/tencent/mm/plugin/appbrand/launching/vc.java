package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class vc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.luggage.sdk.launching.h hVarA = com.tencent.luggage.sdk.launching.k.a(source);
        kotlin.jvm.internal.o.d(hVarA);
        com.tencent.luggage.sdk.launching.h hVarA2 = com.tencent.luggage.sdk.launching.k.a(source);
        kotlin.jvm.internal.o.d(hVarA2);
        com.tencent.luggage.sdk.launching.h hVarA3 = com.tencent.luggage.sdk.launching.k.a(source);
        kotlin.jvm.internal.o.d(hVarA3);
        return new WeAppOpenUICallbackIPCProxy(hVarA, hVarA2, hVarA3);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WeAppOpenUICallbackIPCProxy[i16];
    }
}
