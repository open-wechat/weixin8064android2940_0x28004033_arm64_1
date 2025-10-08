package com.tencent.soter.soterserver;

import android.os.Parcel;
import android.os.Parcelable;
import id5.d;

/* loaded from: classes.dex */
public class SoterDeviceResult implements Parcelable {
    public static final Parcelable.Creator<SoterDeviceResult> CREATOR = new d();

    /* renamed from: d */
    public final int f201934d;

    /* renamed from: e */
    public final byte[] f201935e;

    /* renamed from: f */
    public final int f201936f;

    public SoterDeviceResult(Parcel parcel) {
        this.f201934d = parcel.readInt();
        this.f201935e = parcel.createByteArray();
        this.f201936f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f201934d);
        parcel.writeByteArray(this.f201935e);
        parcel.writeInt(this.f201936f);
    }
}
