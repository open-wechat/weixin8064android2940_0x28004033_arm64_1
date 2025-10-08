package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new CheckResUpdateIPCUtils$QueryArgs(parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CheckResUpdateIPCUtils$QueryArgs[i16];
    }
}
