package com.tencent.mm.network;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class RespInfo implements Parcelable {
    public static final Parcelable.Creator<RespInfo> CREATOR = new c3();

    /* renamed from: d */
    public final byte[] f67830d;

    /* renamed from: e */
    public final String f67831e;

    /* renamed from: f */
    public final int f67832f;

    /* renamed from: g */
    public final String f67833g;

    /* renamed from: h */
    public final String f67834h;

    /* renamed from: i */
    public final int f67835i;

    public RespInfo(byte[] bArr, String str, int i16, String str2, String str3, int i17) {
        this.f67830d = bArr;
        this.f67831e = str;
        this.f67832f = i16;
        this.f67833g = str2;
        this.f67834h = str3;
        this.f67835i = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        byte[] bArr = this.f67830d;
        if (bArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        parcel.writeString(this.f67831e);
        parcel.writeInt(this.f67832f);
        parcel.writeString(this.f67833g);
        parcel.writeString(this.f67834h);
        parcel.writeInt(this.f67835i);
    }

    public RespInfo(Parcel parcel) {
        if (parcel.readInt() == 1) {
            byte[] bArr = new byte[parcel.readInt()];
            this.f67830d = bArr;
            parcel.readByteArray(bArr);
        }
        this.f67831e = parcel.readString();
        this.f67832f = parcel.readInt();
        this.f67833g = parcel.readString();
        this.f67834h = parcel.readString();
        this.f67835i = parcel.readInt();
    }
}
