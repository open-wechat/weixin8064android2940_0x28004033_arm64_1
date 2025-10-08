package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class o0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiOperateBackgroundAudio$OperateBackgroundAudioTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOperateBackgroundAudio$OperateBackgroundAudioTask[i16];
    }
}
