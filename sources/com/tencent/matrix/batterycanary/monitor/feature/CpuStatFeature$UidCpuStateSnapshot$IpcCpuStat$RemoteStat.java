package com.tencent.matrix.batterycanary.monitor.feature;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import yg.h1;

/* loaded from: classes10.dex */
public class CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat implements Parcelable {
    public static final Parcelable.Creator<CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat> CREATOR = new h1();

    /* renamed from: d */
    public List f33970d;

    public CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat() {
        this.f33970d = Collections.emptyList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        int size = this.f33970d.size();
        parcel.writeInt(size);
        for (int i17 = 0; i17 < size; i17++) {
            parcel.writeLongArray((long[]) this.f33970d.get(i17));
        }
    }

    public CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat(Parcel parcel) {
        this.f33970d = Collections.emptyList();
        int i16 = parcel.readInt();
        this.f33970d = new ArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            this.f33970d.add(parcel.createLongArray());
        }
    }
}
