package com.tencent.mm.network;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class BufToRespRes implements Parcelable {
    public static final Parcelable.Creator<BufToRespRes> CREATOR = new h();

    /* renamed from: d */
    public final byte[] f67802d;

    /* renamed from: e */
    public final int f67803e;

    /* renamed from: f */
    public final int f67804f;

    /* renamed from: g */
    public final int f67805g;

    /* renamed from: h */
    public final int f67806h;

    /* renamed from: i */
    public final int f67807i;

    /* renamed from: m */
    public final int f67808m;

    /* renamed from: n */
    public final int f67809n;

    /* renamed from: o */
    public final String f67810o;

    public BufToRespRes(byte[] bArr, int i16, int i17, int i18, int i19, int i26, int i27, int i28, String str) {
        this.f67802d = bArr;
        this.f67803e = i16;
        this.f67804f = i17;
        this.f67805g = i18;
        this.f67806h = i19;
        this.f67807i = i26;
        this.f67808m = i27;
        this.f67809n = i28;
        this.f67810o = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        byte[] bArr = this.f67802d;
        if (bArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.f67803e);
        parcel.writeInt(this.f67804f);
        parcel.writeInt(this.f67805g);
        parcel.writeInt(this.f67806h);
        parcel.writeInt(this.f67807i);
        parcel.writeInt(this.f67808m);
        parcel.writeInt(this.f67809n);
        parcel.writeString(this.f67810o);
    }

    public BufToRespRes(Parcel parcel) {
        if (parcel.readInt() == 1) {
            byte[] bArr = new byte[parcel.readInt()];
            this.f67802d = bArr;
            parcel.readByteArray(bArr);
        }
        this.f67803e = parcel.readInt();
        this.f67804f = parcel.readInt();
        this.f67805g = parcel.readInt();
        this.f67806h = parcel.readInt();
        this.f67807i = parcel.readInt();
        this.f67808m = parcel.readInt();
        this.f67809n = parcel.readInt();
        this.f67810o = parcel.readString();
    }
}
