package com.tencent.mm.sandbox.monitor;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import tq4.lf;
import vn.q;

/* loaded from: classes10.dex */
class ErrLog$Error implements Parcelable {
    public static final Parcelable.Creator<ErrLog$Error> CREATOR = new g();

    /* renamed from: d */
    public final String f181791d;

    /* renamed from: e */
    public final String f181792e;

    /* renamed from: f */
    public final String f181793f;

    /* renamed from: g */
    public final long f181794g;

    /* renamed from: h */
    public final String f181795h;

    /* renamed from: i */
    public final boolean f181796i;

    public ErrLog$Error(String str, String str2, long j16, String str3, boolean z16) {
        StringBuilder sb6 = new StringBuilder();
        int i16 = lf.f366620a;
        sb6.append(q.f384892a);
        sb6.append("_");
        sb6.append(lf.f366626g);
        sb6.append("_");
        sb6.append(Build.CPU_ABI);
        this.f181791d = sb6.toString();
        this.f181792e = str;
        this.f181793f = str2;
        this.f181794g = j16;
        this.f181795h = str3;
        this.f181796i = false;
        this.f181796i = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f181792e + "," + this.f181791d + "," + this.f181793f + ",time_" + this.f181794g + ",error_" + this.f181795h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f181792e);
        parcel.writeString(this.f181793f);
        parcel.writeLong(this.f181794g);
        parcel.writeString(this.f181795h);
        parcel.writeByte(this.f181796i ? (byte) 1 : (byte) 0);
    }

    public ErrLog$Error(Parcel parcel) {
        StringBuilder sb6 = new StringBuilder();
        int i16 = lf.f366620a;
        sb6.append(q.f384892a);
        sb6.append("_");
        sb6.append(lf.f366626g);
        sb6.append("_");
        sb6.append(Build.CPU_ABI);
        this.f181791d = sb6.toString();
        this.f181792e = parcel.readString();
        this.f181793f = parcel.readString();
        this.f181794g = parcel.readLong();
        this.f181795h = parcel.readString();
        this.f181796i = parcel.readByte() != 0;
    }
}
