package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class cf implements Parcelable.Creator {
    public cf(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new PublishTextStatusResult(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PublishTextStatusResult[i16];
    }
}
