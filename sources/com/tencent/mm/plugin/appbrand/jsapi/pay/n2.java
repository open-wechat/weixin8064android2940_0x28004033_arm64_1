package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class n2 implements Parcelable.Creator {
    public n2(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new RequestMedicalInsurancePayRequest(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RequestMedicalInsurancePayRequest[i16];
    }
}
