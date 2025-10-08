package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class n0 implements Parcelable.Creator {
    public n0(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new JsApiShareFinderOrder$ShareFinderOrderTask(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiShareFinderOrder$ShareFinderOrderTask[i16];
    }
}
