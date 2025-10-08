package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new AttachmentGCFileSystem(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AttachmentGCFileSystem[i16];
    }
}
