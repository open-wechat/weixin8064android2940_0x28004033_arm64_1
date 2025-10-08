package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiChooseBizPoi$BizPoiLaunchResponse((Intent) parcel.readParcelable(JsApiChooseBizPoi$BizPoiLaunchResponse.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiChooseBizPoi$BizPoiLaunchResponse[i16];
    }
}
