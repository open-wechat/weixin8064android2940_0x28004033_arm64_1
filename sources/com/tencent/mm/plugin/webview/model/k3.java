package com.tencent.mm.plugin.webview.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class k3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SendDataToH5Event(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SendDataToH5Event[i16];
    }
}
