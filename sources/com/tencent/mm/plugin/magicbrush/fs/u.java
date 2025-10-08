package com.tencent.mm.plugin.magicbrush.fs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        long j16 = parcel.readLong();
        long j17 = parcel.readLong();
        long j18 = parcel.readLong();
        int i16 = parcel.readInt();
        HashMap map = new HashMap(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            map.put(parcel.readString(), parcel.readString());
        }
        return new MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams(string, j16, j17, j18, map);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams[i16];
    }
}
