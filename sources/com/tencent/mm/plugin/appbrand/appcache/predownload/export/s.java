package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs(parcel.readString(), parcel.readString(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs[i16];
    }
}
