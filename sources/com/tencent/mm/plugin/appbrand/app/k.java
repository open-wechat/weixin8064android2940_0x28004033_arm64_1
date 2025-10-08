package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandMixExportLogicService$AppBrandOnStartReportCanvasDataEvent(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandMixExportLogicService$AppBrandOnStartReportCanvasDataEvent[i16];
    }
}
