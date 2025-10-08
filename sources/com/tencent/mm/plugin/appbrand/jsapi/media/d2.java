package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class d2 implements Parcelable.Creator {
    public d2(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JSApiBizChooseImage$ChooseTaskRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JSApiBizChooseImage$ChooseTaskRequest[i16];
    }
}
