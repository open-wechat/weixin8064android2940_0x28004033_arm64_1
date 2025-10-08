package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new JsApiChooseBizPoi$BizPoiResponse(parcel.readInt(), parcel.readInt() == 0 ? null : JsApiChooseBizPoi$BizPoiLaunchResponse.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? JsApiChooseBizPoi$BizPoiTaskResponse.CREATOR.createFromParcel(parcel) : null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiChooseBizPoi$BizPoiResponse[i16];
    }
}
