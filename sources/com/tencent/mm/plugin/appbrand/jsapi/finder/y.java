package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class y implements Parcelable.Creator {
    public y(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickRequest[i16];
    }
}
