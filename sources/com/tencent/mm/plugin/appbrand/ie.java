package com.tencent.mm.plugin.appbrand;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class ie implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult(parcel.readInt() != 0, (AppBrandInitConfigWC) parcel.readParcelable(RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult.class.getClassLoader()), (AppBrandStatObject) parcel.readParcelable(RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RuntimeMigrateRestartHelper$MigrateRestartPreLaunchResult[i16];
    }
}
