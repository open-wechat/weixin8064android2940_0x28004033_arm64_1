package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class j1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask[i16];
    }
}
