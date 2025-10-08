package com.tencent.mm.feature.appbrand.support;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        yr.d dVar;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord.CREATOR.createFromParcel(parcel));
        }
        int i18 = parcel.readInt();
        yr.d[] dVarArrValues = yr.d.values();
        int length = dVarArrValues.length;
        int i19 = 0;
        while (true) {
            if (i19 >= length) {
                dVar = yr.d.WASERVICE;
                break;
            }
            yr.d dVar2 = dVarArrValues[i19];
            if (dVar2.ordinal() == i18) {
                dVar = dVar2;
                break;
            }
            i19++;
        }
        return new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess(string, arrayList, dVar, parcel.readInt() != 0, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess[i16];
    }
}
