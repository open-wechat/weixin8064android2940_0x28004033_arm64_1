package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class v4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new RC4EncryptedFileSystem(parcel, (v4) null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RC4EncryptedFileSystem[i16];
    }
}
