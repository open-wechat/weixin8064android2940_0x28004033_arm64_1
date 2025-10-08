package com.tencent.mm.minigame.download.mmdownloader;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiAddDownloadTaskForWVA$AddDownloadTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiAddDownloadTaskForWVA$AddDownloadTask[i16];
    }
}
