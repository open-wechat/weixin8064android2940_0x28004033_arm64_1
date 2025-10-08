package com.tencent.mm.ui.mmfb.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ui.mmfb.sdk.LoginClient;

/* loaded from: classes10.dex */
public class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new LoginClient.Request(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LoginClient.Request[i16];
    }
}
