package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class w2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask = new JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask();
        jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.q(parcel);
        return jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask[i16];
    }
}
