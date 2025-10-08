package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class v implements Parcelable.Creator {
    public v(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        boolean z16 = parcel.readByte() != 0;
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        return new MMUserPrivacyProtectInfo(z16, string);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MMUserPrivacyProtectInfo[i16];
    }
}
