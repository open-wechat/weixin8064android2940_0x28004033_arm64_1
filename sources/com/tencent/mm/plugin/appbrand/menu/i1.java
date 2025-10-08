package com.tencent.mm.plugin.appbrand.menu;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class i1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new WxaMenuHelper$GetCopyPathMenuExpireTimeTask(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaMenuHelper$GetCopyPathMenuExpireTimeTask[i16];
    }
}
