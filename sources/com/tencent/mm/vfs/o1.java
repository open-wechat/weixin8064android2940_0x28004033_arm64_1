package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class o1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ExpireFileSystem(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ExpireFileSystem[i16];
    }
}
