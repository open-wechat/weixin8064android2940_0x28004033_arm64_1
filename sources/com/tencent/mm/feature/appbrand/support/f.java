package com.tencent.mm.feature.appbrand.support;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        yr.d dVar;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        int i16 = parcel.readInt();
        yr.d[] dVarArrValues = yr.d.values();
        int length = dVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                dVar = yr.d.WASERVICE;
                break;
            }
            dVar = dVarArrValues[i17];
            if (dVar.ordinal() == i16) {
                break;
            }
            i17++;
        }
        return new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord(string, dVar, parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord[i16];
    }
}
