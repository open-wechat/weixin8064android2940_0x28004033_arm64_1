package com.tencent.mm.sdk.platformtools;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData = new BackwardSupportUtil$ExifHelper$LatLongData();
        backwardSupportUtil$ExifHelper$LatLongData.f181919d = parcel.readFloat();
        backwardSupportUtil$ExifHelper$LatLongData.f181920e = parcel.readFloat();
        return backwardSupportUtil$ExifHelper$LatLongData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BackwardSupportUtil$ExifHelper$LatLongData[i16];
    }
}
