package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        JsApiChooseBizPoi$BizPoiGpsInfo jsApiChooseBizPoi$BizPoiGpsInfoCreateFromParcel = JsApiChooseBizPoi$BizPoiGpsInfo.CREATOR.createFromParcel(parcel);
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(JsApiChooseBizPoi$BizPoiGpsInfo.CREATOR.createFromParcel(parcel));
        }
        return new JsApiChooseBizPoi$BizPoiTaskRequest(string, jsApiChooseBizPoi$BizPoiGpsInfoCreateFromParcel, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiChooseBizPoi$BizPoiTaskRequest[i16];
    }
}
