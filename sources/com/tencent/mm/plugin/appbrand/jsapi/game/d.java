package com.tencent.mm.plugin.appbrand.jsapi.game;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.game.JsApiOpenGameDetail$OpenGameDetailTask;

/* loaded from: classes8.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailRequest(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailRequest[i16];
    }
}
