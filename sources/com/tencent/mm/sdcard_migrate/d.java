package com.tencent.mm.sdcard_migrate;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        int i16 = parcel.readInt();
        if (i16 != -33554431) {
            throw new IllegalStateException("Version mismatch, expected: " + Integer.toHexString(-33554431) + ", got: " + Integer.toHexString(i16));
        }
        ExtStorageMigrateMonitor$PendingOps extStorageMigrateMonitor$PendingOps = new ExtStorageMigrateMonitor$PendingOps(null);
        int i17 = parcel.readInt();
        for (int i18 = 0; i18 < i17; i18++) {
            extStorageMigrateMonitor$PendingOps.f181855d.add(new e(parcel.readLong(), parcel.readLong(), parcel.readLong()));
        }
        int i19 = parcel.readInt();
        for (int i26 = 0; i26 < i19; i26++) {
            extStorageMigrateMonitor$PendingOps.f181856e.add(new f(parcel.readInt(), parcel.readString(), parcel.readString()));
        }
        return extStorageMigrateMonitor$PendingOps;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ExtStorageMigrateMonitor$PendingOps[i16];
    }
}
