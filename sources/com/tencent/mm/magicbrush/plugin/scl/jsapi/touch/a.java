package com.tencent.mm.magicbrush.plugin.scl.jsapi.touch;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MBJsApiSetGestureRects$IPCCallback(parcel.readLong(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MBJsApiSetGestureRects$IPCCallback[i16];
    }
}
