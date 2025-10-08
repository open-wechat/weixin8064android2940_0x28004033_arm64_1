package com.tencent.mm.plugin.appbrand.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;

/* loaded from: classes8.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest(parcel.readString(), (WxaPkgWrappingInfo) parcel.readParcelable(AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest.class.getClassLoader()), parcel.createStringArray());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandLaunchPreCompileAndGenCodeCacheLogic$IPCPreCompileRequest[i16];
    }
}
