package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public final class q0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new WxaPkgStorageExportServiceIPC$PkgParams(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaPkgStorageExportServiceIPC$PkgParams[i16];
    }
}
