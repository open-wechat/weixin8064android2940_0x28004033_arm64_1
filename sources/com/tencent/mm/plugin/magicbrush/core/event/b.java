package com.tencent.mm.plugin.magicbrush.core.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MagicBrushServerEvent$RequestTypeForAppBrand(parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MagicBrushServerEvent$RequestTypeForAppBrand[i16];
    }
}
