package com.tencent.mm.booter.notification;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public class j0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new NotificationItem(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NotificationItem[i16];
    }
}
