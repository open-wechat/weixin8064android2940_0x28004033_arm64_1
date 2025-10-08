package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.util.Arrays;
import k9.b;

/* loaded from: classes11.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = new b();

    /* renamed from: d */
    public final int f25792d;

    /* renamed from: e */
    public final int f25793e;

    /* renamed from: f */
    public final int f25794f;

    /* renamed from: g */
    public final byte[] f25795g;

    /* renamed from: h */
    public int f25796h;

    public ColorInfo(int i16, int i17, int i18, byte[] bArr) {
        this.f25792d = i16;
        this.f25793e = i17;
        this.f25794f = i18;
        this.f25795g = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ColorInfo.class == obj.getClass()) {
            ColorInfo colorInfo = (ColorInfo) obj;
            if (this.f25792d == colorInfo.f25792d && this.f25793e == colorInfo.f25793e && this.f25794f == colorInfo.f25794f && Arrays.equals(this.f25795g, colorInfo.f25795g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f25796h == 0) {
            this.f25796h = ((((((u5.CTRL_INDEX + this.f25792d) * 31) + this.f25793e) * 31) + this.f25794f) * 31) + Arrays.hashCode(this.f25795g);
        }
        return this.f25796h;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ColorInfo(");
        sb6.append(this.f25792d);
        sb6.append(", ");
        sb6.append(this.f25793e);
        sb6.append(", ");
        sb6.append(this.f25794f);
        sb6.append(", ");
        sb6.append(this.f25795g != null);
        sb6.append(")");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f25792d);
        parcel.writeInt(this.f25793e);
        parcel.writeInt(this.f25794f);
        byte[] bArr = this.f25795g;
        parcel.writeInt(bArr != null ? 1 : 0);
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    public ColorInfo(Parcel parcel) {
        this.f25792d = parcel.readInt();
        this.f25793e = parcel.readInt();
        this.f25794f = parcel.readInt();
        this.f25795g = parcel.readInt() != 0 ? parcel.createByteArray() : null;
    }
}
