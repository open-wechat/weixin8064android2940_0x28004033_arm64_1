package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class dc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new ShowFallbackErrorReloadUIRequest((AppBrandInitConfigWC) parcel.readParcelable(ShowFallbackErrorReloadUIRequest.class.getClassLoader()), (AppBrandStatObject) parcel.readParcelable(ShowFallbackErrorReloadUIRequest.class.getClassLoader()), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ShowFallbackErrorReloadUIRequest[i16];
    }
}
