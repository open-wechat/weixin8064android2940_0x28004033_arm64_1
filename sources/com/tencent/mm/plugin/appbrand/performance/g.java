package com.tencent.mm.plugin.appbrand.performance;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        AppBrandPerformanceManager$SetAppPerformanceModeTask appBrandPerformanceManager$SetAppPerformanceModeTask = new AppBrandPerformanceManager$SetAppPerformanceModeTask();
        appBrandPerformanceManager$SetAppPerformanceModeTask.q(parcel);
        return appBrandPerformanceManager$SetAppPerformanceModeTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandPerformanceManager$SetAppPerformanceModeTask[i16];
    }
}
