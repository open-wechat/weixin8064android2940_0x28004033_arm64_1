package com.tencent.soter.soterserver;

import android.os.Parcel;
import android.os.Parcelable;
import id5.e;

/* loaded from: classes10.dex */
public class SoterExportResult implements Parcelable {
    public static final Parcelable.Creator<SoterExportResult> CREATOR = new e();

    /* renamed from: d */
    public final int f201937d;

    /* renamed from: e */
    public final byte[] f201938e;

    /* renamed from: f */
    public final int f201939f;

    public SoterExportResult(Parcel parcel) {
        this.f201937d = parcel.readInt();
        this.f201938e = parcel.createByteArray();
        this.f201939f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f201937d);
        parcel.writeByteArray(this.f201938e);
        parcel.writeInt(this.f201939f);
    }
}
