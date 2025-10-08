package com.tencent.mm.ipcinvoker.type;

import android.os.Parcel;
import android.os.Parcelable;
import cf0.c;

/* loaded from: classes11.dex */
public class IPCDouble implements Parcelable {
    public static final Parcelable.Creator<IPCDouble> CREATOR = new c();

    /* renamed from: d, reason: collision with root package name */
    public double f64402d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IPCDouble) {
            return this.f64402d == ((IPCDouble) obj).f64402d;
        }
        if (obj instanceof Double) {
            return obj.equals(Double.valueOf(this.f64402d));
        }
        return false;
    }

    public String toString() {
        return Double.toString(this.f64402d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeDouble(this.f64402d);
    }
}
