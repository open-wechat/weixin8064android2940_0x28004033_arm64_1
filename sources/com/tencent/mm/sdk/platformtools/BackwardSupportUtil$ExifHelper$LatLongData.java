package com.tencent.mm.sdk.platformtools;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class BackwardSupportUtil$ExifHelper$LatLongData implements Parcelable {
    public static final Parcelable.Creator<BackwardSupportUtil$ExifHelper$LatLongData> CREATOR = new k();

    /* renamed from: d */
    public float f181919d;

    /* renamed from: e */
    public float f181920e;

    public BackwardSupportUtil$ExifHelper$LatLongData() {
        this.f181919d = 0.0f;
        this.f181920e = 0.0f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BackwardSupportUtil$ExifHelper$LatLongData)) {
            return false;
        }
        BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData = (BackwardSupportUtil$ExifHelper$LatLongData) obj;
        return Math.abs(this.f181919d - backwardSupportUtil$ExifHelper$LatLongData.f181919d) < 1.0E-6f && Math.abs(this.f181920e - backwardSupportUtil$ExifHelper$LatLongData.f181920e) < 1.0E-6f;
    }

    public int hashCode() {
        return ((int) (this.f181919d * 10000.0f)) + ((int) (this.f181920e * 10000.0f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeFloat(this.f181919d);
        parcel.writeFloat(this.f181920e);
    }

    public BackwardSupportUtil$ExifHelper$LatLongData(float f16, float f17) {
        this.f181919d = f16;
        this.f181920e = f17;
    }
}
