package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class z1 implements Parcelable.Creator {
    public z1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest[i16];
    }
}
