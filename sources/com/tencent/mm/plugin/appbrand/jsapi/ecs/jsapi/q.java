package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class q implements Parcelable.Creator {
    public q(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageRequest[i16];
    }
}
