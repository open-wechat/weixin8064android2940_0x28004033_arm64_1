package com.tencent.mm.plugin.cdndownloader.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import sn1.b;

/* loaded from: classes9.dex */
public class CDNTaskState implements Parcelable {
    public static final Parcelable.Creator<CDNTaskState> CREATOR = new b();

    /* renamed from: d */
    public int f90130d = -100;

    /* renamed from: e */
    public long f90131e = 0;

    /* renamed from: f */
    public long f90132f = 0;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f90130d);
        parcel.writeLong(this.f90131e);
        parcel.writeLong(this.f90132f);
    }
}
