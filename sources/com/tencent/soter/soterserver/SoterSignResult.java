package com.tencent.soter.soterserver;

import android.os.Parcel;
import android.os.Parcelable;
import id5.h;

/* loaded from: classes10.dex */
public class SoterSignResult implements Parcelable {
    public static final Parcelable.Creator<SoterSignResult> CREATOR = new h();

    /* renamed from: d */
    public final int f201943d;

    /* renamed from: e */
    public final byte[] f201944e;

    /* renamed from: f */
    public final int f201945f;

    public SoterSignResult(Parcel parcel) {
        this.f201943d = parcel.readInt();
        this.f201944e = parcel.createByteArray();
        this.f201945f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f201943d);
        parcel.writeByteArray(this.f201944e);
        parcel.writeInt(this.f201945f);
    }
}
