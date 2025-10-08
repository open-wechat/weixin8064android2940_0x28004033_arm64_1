package com.tencent.matrix.lifecycle.supervisor;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public final class e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel src) {
        kotlin.jvm.internal.o.g(src, "src");
        return new ProcessToken(src);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ProcessToken[i16];
    }
}
