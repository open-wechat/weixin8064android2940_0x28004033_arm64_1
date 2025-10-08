package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CombinedFileSystem(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CombinedFileSystem[i16];
    }
}
