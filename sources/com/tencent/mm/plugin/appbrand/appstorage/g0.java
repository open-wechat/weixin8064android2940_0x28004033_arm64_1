package com.tencent.mm.plugin.appbrand.appstorage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        long j16 = parcel.readLong();
        long j17 = parcel.readLong();
        long j18 = parcel.readLong();
        int i16 = parcel.readInt();
        HashMap map = new HashMap(i16);
        int i17 = 0;
        for (int i18 = 0; i18 != i16; i18++) {
            map.put(parcel.readString(), parcel.readString());
        }
        boolean z16 = parcel.readInt() != 0;
        long j19 = parcel.readLong();
        int i19 = parcel.readInt();
        long j26 = parcel.readLong();
        boolean z17 = parcel.readInt() != 0;
        int i26 = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i26);
        while (i17 != i26) {
            linkedHashMap.put(parcel.readString(), parcel.createStringArrayList());
            i17++;
            i26 = i26;
        }
        return new AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams(string, j16, j17, j18, map, z16, j19, i19, j26, z17, linkedHashMap);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams[i16];
    }
}
