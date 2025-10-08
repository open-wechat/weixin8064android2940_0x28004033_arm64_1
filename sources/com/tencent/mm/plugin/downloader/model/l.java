package com.tencent.mm.plugin.downloader.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new DownloadChecker$DownloadInterceptBean(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new DownloadChecker$DownloadInterceptBean[i16];
    }
}
