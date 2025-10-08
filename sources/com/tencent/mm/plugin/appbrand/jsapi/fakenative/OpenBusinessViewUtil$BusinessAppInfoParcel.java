package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
class OpenBusinessViewUtil$BusinessAppInfoParcel implements Parcelable {
    public static final Parcelable.Creator<OpenBusinessViewUtil$BusinessAppInfoParcel> CREATOR = new e0();

    /* renamed from: d */
    public String f76115d;

    /* renamed from: e */
    public long f76116e;

    /* renamed from: f */
    public long f76117f;

    /* renamed from: g */
    public byte[] f76118g;

    public OpenBusinessViewUtil$BusinessAppInfoParcel() {
        this.f76116e = 0L;
        this.f76117f = 0L;
        this.f76118g = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76115d);
        parcel.writeLong(this.f76116e);
        parcel.writeLong(this.f76117f);
        byte[] bArr = this.f76118g;
        if (bArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(this.f76118g);
        }
    }

    public OpenBusinessViewUtil$BusinessAppInfoParcel(Parcel parcel) {
        this.f76116e = 0L;
        this.f76117f = 0L;
        this.f76118g = null;
        this.f76115d = parcel.readString();
        this.f76116e = parcel.readLong();
        this.f76117f = parcel.readLong();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            this.f76118g = bArr;
            parcel.readByteArray(bArr);
        }
    }
}
