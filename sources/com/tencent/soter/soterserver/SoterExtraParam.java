package com.tencent.soter.soterserver;

import android.os.Parcel;
import android.os.Parcelable;
import id5.f;

/* loaded from: classes10.dex */
public class SoterExtraParam implements Parcelable {
    public static final Parcelable.Creator<SoterExtraParam> CREATOR = new f();

    /* renamed from: d */
    public final Object f201940d;

    public SoterExtraParam(Parcel parcel) {
        this.f201940d = parcel.readValue(getClass().getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeValue(this.f201940d);
    }
}
