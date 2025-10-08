package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class k6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new LuggageUploadMediaFileManager$UploadMediaFileTask(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LuggageUploadMediaFileManager$UploadMediaFileTask[i16];
    }
}
