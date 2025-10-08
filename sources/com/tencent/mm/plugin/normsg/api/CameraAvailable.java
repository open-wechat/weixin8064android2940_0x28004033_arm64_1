package com.tencent.mm.plugin.normsg.api;

import android.os.Parcel;
import android.os.Parcelable;
import xc3.b;

/* loaded from: classes11.dex */
public class CameraAvailable implements Parcelable {
    public static final Parcelable.Creator<CameraAvailable> CREATOR = new b();

    /* renamed from: d */
    public final String f143576d;

    /* renamed from: e */
    public final boolean f143577e;

    /* renamed from: f */
    public final long f143578f;

    public CameraAvailable(String str, long j16, boolean z16) {
        this.f143576d = str;
        this.f143577e = z16;
        this.f143578f = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f143576d);
        parcel.writeByte(this.f143577e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f143578f);
    }

    public CameraAvailable(Parcel parcel) {
        this.f143576d = parcel.readString();
        this.f143577e = parcel.readByte() != 0;
        this.f143578f = parcel.readLong();
    }
}
