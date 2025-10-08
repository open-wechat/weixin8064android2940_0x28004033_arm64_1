package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class y1 implements Parcelable.Creator {
    public y1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new JSApiBizChooseImage$ChooseResult(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JSApiBizChooseImage$ChooseResult[i16];
    }
}
