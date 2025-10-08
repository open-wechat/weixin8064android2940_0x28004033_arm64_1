package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class a2 implements Parcelable.Creator {
    public a2(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        int i16 = parcel.readInt();
        String string2 = parcel.readString();
        return new JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse(string, i16, string2 != null ? string2 : "");
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse[i16];
    }
}
