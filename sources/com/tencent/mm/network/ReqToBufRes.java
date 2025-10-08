package com.tencent.mm.network;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class ReqToBufRes implements Parcelable {
    public static final Parcelable.Creator<ReqToBufRes> CREATOR = new b3();

    /* renamed from: d */
    public final byte[] f67828d;

    /* renamed from: e */
    public final int f67829e;

    public ReqToBufRes(byte[] bArr, int i16) {
        this.f67828d = bArr;
        this.f67829e = i16;
    }

    public int a() {
        return this.f67829e;
    }

    public byte[] b() {
        return this.f67828d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        byte[] bArr = this.f67828d;
        parcel.writeInt(bArr.length);
        parcel.writeByteArray(bArr);
        parcel.writeInt(this.f67829e);
    }

    public ReqToBufRes(Parcel parcel) {
        byte[] bArr = new byte[parcel.readInt()];
        this.f67828d = bArr;
        parcel.readByteArray(bArr);
        this.f67829e = parcel.readInt();
    }
}
