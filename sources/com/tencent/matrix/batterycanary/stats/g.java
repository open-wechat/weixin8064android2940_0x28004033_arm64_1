package com.tencent.matrix.batterycanary.stats;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.batterycanary.stats.BatteryRecord;

/* loaded from: classes11.dex */
public class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new BatteryRecord.ReportRecord.ThreadInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BatteryRecord.ReportRecord.ThreadInfo[i16];
    }
}
