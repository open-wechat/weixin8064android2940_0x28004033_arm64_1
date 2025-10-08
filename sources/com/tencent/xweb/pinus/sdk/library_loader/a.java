package com.tencent.xweb.pinus.sdk.library_loader;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.xweb.pinus.sdk.library_loader.Linker;

/* loaded from: classes6.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new Linker.LibInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new Linker.LibInfo[i16];
    }
}
