package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiOpenAdCanvas$JsApiOpenAdCanvasTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOpenAdCanvas$JsApiOpenAdCanvasTask[i16];
    }
}
