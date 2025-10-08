package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet(parcel.readInt() != 0, parcel.readString(), (IPCString) parcel.readParcelable(JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet[i16];
    }
}
