package com.tencent.mm.plugin.appbrand.task.preload;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.task.preload.AppBrandBatchPreloadController;

/* loaded from: classes8.dex */
public class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandBatchPreloadController.TaskParamsCallPredownload(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandBatchPreloadController.TaskParamsCallPredownload[0];
    }
}
