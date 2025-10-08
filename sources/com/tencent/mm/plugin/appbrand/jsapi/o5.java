package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public final class o5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiGamelifeManager$GetGameLifeRedCountData(parcel.readInt(), parcel.readString(), parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiGamelifeManager$GetGameLifeRedCountData[i16];
    }
}
