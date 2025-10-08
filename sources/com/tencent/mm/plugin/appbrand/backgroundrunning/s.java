package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged[i16];
    }
}
