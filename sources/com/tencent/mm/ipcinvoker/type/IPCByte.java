package com.tencent.mm.ipcinvoker.type;

import android.os.Parcel;
import android.os.Parcelable;
import cf0.b;

/* loaded from: classes6.dex */
public class IPCByte implements Parcelable {
    public static final Parcelable.Creator<IPCByte> CREATOR = new b();

    /* renamed from: d, reason: collision with root package name */
    public byte f64401d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IPCByte) {
            return this.f64401d == ((IPCByte) obj).f64401d;
        }
        if (obj instanceof Byte) {
            return obj.equals(Byte.valueOf(this.f64401d));
        }
        return false;
    }

    public String toString() {
        return Integer.toString(this.f64401d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f64401d);
    }
}
