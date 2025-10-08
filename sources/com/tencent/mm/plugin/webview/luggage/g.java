package com.tencent.mm.plugin.webview.luggage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.webview.luggage.DownloadProgressImageView;

/* loaded from: classes12.dex */
public class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new DownloadProgressImageView.DownloadTaskInfo(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new DownloadProgressImageView.DownloadTaskInfo[i16];
    }
}
