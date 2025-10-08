package com.tencent.mm.plugin.appbrand;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class fd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        ReportStorageSizeTask reportStorageSizeTask = new ReportStorageSizeTask();
        reportStorageSizeTask.q(parcel);
        return reportStorageSizeTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ReportStorageSizeTask[i16];
    }
}
