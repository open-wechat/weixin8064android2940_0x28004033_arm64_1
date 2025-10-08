package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class w1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        JsApiPausePlayVoice$PausePlayVoice jsApiPausePlayVoice$PausePlayVoice = new JsApiPausePlayVoice$PausePlayVoice();
        jsApiPausePlayVoice$PausePlayVoice.q(parcel);
        return jsApiPausePlayVoice$PausePlayVoice;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiPausePlayVoice$PausePlayVoice[i16];
    }
}
