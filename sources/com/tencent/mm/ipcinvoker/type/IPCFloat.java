package com.tencent.mm.ipcinvoker.type;

import android.os.Parcel;
import android.os.Parcelable;
import cf0.d;

/* loaded from: classes9.dex */
public class IPCFloat implements Parcelable {
    public static final Parcelable.Creator<IPCFloat> CREATOR = new d();

    /* renamed from: d, reason: collision with root package name */
    public float f64403d;

    public IPCFloat(float f16) {
        this.f64403d = f16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IPCFloat) {
            return this.f64403d == ((IPCFloat) obj).f64403d;
        }
        if (obj instanceof Float) {
            return obj.equals(Float.valueOf(this.f64403d));
        }
        return false;
    }

    public String toString() {
        return Float.toString(this.f64403d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeFloat(this.f64403d);
    }
}
