package com.tencent.mm.plugin.remittance.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new BusiRemittanceResp(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BusiRemittanceResp[i16];
    }
}
