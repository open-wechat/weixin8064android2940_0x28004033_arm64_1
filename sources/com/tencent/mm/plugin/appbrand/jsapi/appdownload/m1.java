package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class m1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiQueryDownloadTaskForNative$QueryDownloadTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiQueryDownloadTaskForNative$QueryDownloadTask[i16];
    }
}
