package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class s0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiReportCrossPlatformPayParameter(parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiReportCrossPlatformPayParameter[i16];
    }
}
