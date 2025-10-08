package com.tencent.mm.plugin.appbrand.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI;

/* loaded from: classes8.dex */
public class y0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AppBrandAuthorizeUI.AuthStateChangedByUserEvent(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandAuthorizeUI.AuthStateChangedByUserEvent[i16];
    }
}
