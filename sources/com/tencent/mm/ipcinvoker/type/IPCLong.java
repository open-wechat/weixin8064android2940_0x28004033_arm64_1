package com.tencent.mm.ipcinvoker.type;

import android.os.Parcel;
import android.os.Parcelable;
import cf0.f;

/* loaded from: classes.dex */
public class IPCLong implements Parcelable {
    public static final Parcelable.Creator<IPCLong> CREATOR = new f();

    /* renamed from: d, reason: collision with root package name */
    public long f64405d;

    public IPCLong(long j16) {
        this.f64405d = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IPCLong) {
            return this.f64405d == ((IPCLong) obj).f64405d;
        }
        if (obj instanceof Long) {
            return obj.equals(Long.valueOf(this.f64405d));
        }
        return false;
    }

    public String toString() {
        return Long.toString(this.f64405d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f64405d);
    }
}
