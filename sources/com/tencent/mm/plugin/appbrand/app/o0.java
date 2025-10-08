package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class o0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        AppBrandProcessSuicideLogic$RebootProcessAndTask appBrandProcessSuicideLogic$RebootProcessAndTask = new AppBrandProcessSuicideLogic$RebootProcessAndTask();
        appBrandProcessSuicideLogic$RebootProcessAndTask.q(parcel);
        return appBrandProcessSuicideLogic$RebootProcessAndTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandProcessSuicideLogic$RebootProcessAndTask[i16];
    }
}
