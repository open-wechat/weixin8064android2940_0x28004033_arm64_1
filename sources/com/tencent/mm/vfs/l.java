package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class l implements Parcelable.Creator {

    /* renamed from: a */
    public static final AssetsSchemeResolver f199725a = new AssetsSchemeResolver(null);

    public l(j jVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return f199725a;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AssetsSchemeResolver[i16];
    }
}
