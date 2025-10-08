package com.tencent.soter.soterserver;

import android.os.Parcel;
import android.os.Parcelable;
import id5.g;

/* loaded from: classes10.dex */
public class SoterSessionResult implements Parcelable {
    public static final Parcelable.Creator<SoterSessionResult> CREATOR = new g();

    /* renamed from: d */
    public final long f201941d;

    /* renamed from: e */
    public final int f201942e;

    public SoterSessionResult(Parcel parcel) {
        this.f201941d = parcel.readLong();
        this.f201942e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f201941d);
        parcel.writeInt(this.f201942e);
    }
}
