package com.tencent.mm.feature.appbrand.support;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            arrayList.add(AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess.CREATOR.createFromParcel(parcel));
        }
        return new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap(arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap[i16];
    }
}
