package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new WxaPkgDownloaderExportServiceIPC$DownloadPkgResult(parcel.readInt() != 0, (ContentValues) parcel.readParcelable(WxaPkgDownloaderExportServiceIPC$DownloadPkgResult.class.getClassLoader()), parcel.readString(), parcel.readInt(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaPkgDownloaderExportServiceIPC$DownloadPkgResult[i16];
    }
}
