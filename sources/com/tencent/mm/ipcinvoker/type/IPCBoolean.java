package com.tencent.mm.ipcinvoker.type;

import android.os.Parcel;
import android.os.Parcelable;
import cf0.a;

/* loaded from: classes.dex */
public class IPCBoolean implements Parcelable {
    public static final Parcelable.Creator<IPCBoolean> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public boolean f64400d;

    public IPCBoolean(boolean z16) {
        this.f64400d = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IPCBoolean) {
            return this.f64400d == ((IPCBoolean) obj).f64400d;
        }
        if (obj instanceof Boolean) {
            return obj.equals(Boolean.valueOf(this.f64400d));
        }
        return false;
    }

    public String toString() {
        return Boolean.toString(this.f64400d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f64400d ? 1 : 0);
    }
}
