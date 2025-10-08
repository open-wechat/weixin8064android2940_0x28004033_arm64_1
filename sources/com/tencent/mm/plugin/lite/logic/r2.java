package com.tencent.mm.plugin.lite.logic;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class r2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        MMLiteAppScheduleData mMLiteAppScheduleData = new MMLiteAppScheduleData();
        mMLiteAppScheduleData.f135268d = parcel.readInt();
        mMLiteAppScheduleData.f135269e = parcel.readInt();
        mMLiteAppScheduleData.f135270f = parcel.readString();
        mMLiteAppScheduleData.f135271g = parcel.readString();
        mMLiteAppScheduleData.f135272h = parcel.readByte() == 1;
        mMLiteAppScheduleData.f135273i = parcel.readInt();
        mMLiteAppScheduleData.f135274m = parcel.readLong();
        mMLiteAppScheduleData.f135275n = parcel.readLong();
        return mMLiteAppScheduleData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MMLiteAppScheduleData[i16];
    }
}
