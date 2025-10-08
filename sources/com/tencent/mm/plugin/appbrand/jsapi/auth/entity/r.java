package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class r implements Parcelable.Creator {
    public r(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new MMAuthScopeRiskInfo(parcel.readInt(), parcel.readInt(), String.valueOf(parcel.readString()), String.valueOf(parcel.readString()), String.valueOf(parcel.readString()), String.valueOf(parcel.readString()), (MMAuthScopeRiskWxaAppInfo) parcel.readParcelable(MMAuthScopeRiskWxaAppInfo.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MMAuthScopeRiskInfo[i16];
    }
}
