package com.tencent.mm.storage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class o2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new ConfigFileStorageProxyMMKV$MMKVTypeObject(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ConfigFileStorageProxyMMKV$MMKVTypeObject[i16];
    }
}
