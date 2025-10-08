package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class AppBrandMixExportLogicService$AppBrandOnStartReportCanvasDataEvent implements Parcelable {
    public static final Parcelable.Creator<AppBrandMixExportLogicService$AppBrandOnStartReportCanvasDataEvent> CREATOR = new k();

    /* renamed from: d */
    public final String f70646d;

    public AppBrandMixExportLogicService$AppBrandOnStartReportCanvasDataEvent(Parcel parcel) {
        this.f70646d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f70646d);
    }
}
