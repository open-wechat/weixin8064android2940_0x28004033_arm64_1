package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public final class p0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new DeleteBlockingFileSystem(source, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new DeleteBlockingFileSystem[i16];
    }
}
