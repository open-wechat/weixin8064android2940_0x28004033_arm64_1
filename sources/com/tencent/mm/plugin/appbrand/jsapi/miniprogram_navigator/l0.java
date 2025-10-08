package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class l0 implements Parcelable.Creator {
    public l0(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new MiniProgramNavigatorUglyLogic$ProxyRequest(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MiniProgramNavigatorUglyLogic$ProxyRequest[i16];
    }
}
