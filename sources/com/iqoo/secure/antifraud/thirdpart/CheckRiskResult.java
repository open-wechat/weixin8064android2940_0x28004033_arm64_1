package com.iqoo.secure.antifraud.thirdpart;

import android.os.Parcel;
import android.os.Parcelable;
import cb.a;

/* loaded from: classes11.dex */
public class CheckRiskResult implements Parcelable {
    public static final Parcelable.Creator<CheckRiskResult> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final int f27429d;

    /* renamed from: e, reason: collision with root package name */
    public final int f27430e;

    /* renamed from: f, reason: collision with root package name */
    public final int f27431f;

    public CheckRiskResult(Parcel parcel) {
        this.f27429d = parcel.readInt();
        this.f27430e = parcel.readInt();
        this.f27431f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f27429d);
        parcel.writeInt(this.f27430e);
        parcel.writeInt(this.f27431f);
    }
}
