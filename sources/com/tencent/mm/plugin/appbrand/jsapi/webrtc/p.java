package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiRequestSRFile$GetDownloadStatus(parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiRequestSRFile$GetDownloadStatus[i16];
    }
}
