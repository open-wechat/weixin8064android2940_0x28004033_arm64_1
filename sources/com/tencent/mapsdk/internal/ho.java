package com.tencent.mapsdk.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public final class ho {
    private static <T extends Parcelable> T a(T t16) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeParcelable(t16, 0);
        parcelObtain.setDataPosition(0);
        T t17 = (T) parcelObtain.readParcelable(t16.getClass().getClassLoader());
        parcelObtain.recycle();
        return t17;
    }
}
