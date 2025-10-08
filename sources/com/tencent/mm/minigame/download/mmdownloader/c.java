package com.tencent.mm.minigame.download.mmdownloader;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new JsApiCancelDownloadTaskForWVA$CancelWVATask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiCancelDownloadTaskForWVA$CancelWVATask[i16];
    }
}
