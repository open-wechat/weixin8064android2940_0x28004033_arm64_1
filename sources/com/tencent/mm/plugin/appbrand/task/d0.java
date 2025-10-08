package com.tencent.mm.plugin.appbrand.task;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new AppBrandProcessesManager$AppInitConfigParcelWrapper((AppBrandInitConfigWC) parcel.readParcelable(AppBrandProcessesManager$AppInitConfigParcelWrapper.class.getClassLoader()), (AppBrandStatObject) parcel.readParcelable(AppBrandProcessesManager$AppInitConfigParcelWrapper.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandProcessesManager$AppInitConfigParcelWrapper[i16];
    }
}
