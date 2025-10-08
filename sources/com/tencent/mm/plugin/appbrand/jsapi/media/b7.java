package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes14.dex */
public class b7 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask[i16];
    }
}
