package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;

/* loaded from: classes8.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandAppConfigParserHelper$AheadRequestArgs(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, (WxaPkgWrappingInfo) parcel.readParcelable(AppBrandAppConfigParserHelper$AheadRequestArgs.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandAppConfigParserHelper$AheadRequestArgs[i16];
    }
}
