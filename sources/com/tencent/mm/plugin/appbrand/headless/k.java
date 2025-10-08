package com.tencent.mm.plugin.appbrand.headless;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new BindRemoteServiceData((AppBrandInitConfigWC) parcel.readParcelable(BindRemoteServiceData.class.getClassLoader()), (AppBrandStatObject) parcel.readParcelable(BindRemoteServiceData.class.getClassLoader()), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BindRemoteServiceData[i16];
    }
}
