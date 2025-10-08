package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.y1;

/* loaded from: classes6.dex */
public class GetOnLineInfoInfoResult implements Parcelable {
    public static final Parcelable.Creator<GetOnLineInfoInfoResult> CREATOR = new y1();

    /* renamed from: d */
    public int f72930d;

    /* renamed from: e */
    public int f72931e;

    /* renamed from: f */
    public boolean f72932f;

    /* renamed from: g */
    public boolean f72933g;

    /* renamed from: h */
    public boolean f72934h;

    public GetOnLineInfoInfoResult() {
        this.f72930d = -1;
        this.f72931e = 0;
        this.f72932f = false;
        this.f72933g = false;
        this.f72934h = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetOnLineInfoInfoResult)) {
            return false;
        }
        GetOnLineInfoInfoResult getOnLineInfoInfoResult = (GetOnLineInfoInfoResult) obj;
        return this.f72930d == getOnLineInfoInfoResult.f72930d && this.f72931e == getOnLineInfoInfoResult.f72931e && this.f72932f == getOnLineInfoInfoResult.f72932f && this.f72933g == getOnLineInfoInfoResult.f72933g && this.f72934h == getOnLineInfoInfoResult.f72934h;
    }

    public String toString() {
        return "GetOnLineInfoInfoResult{iconType=" + this.f72930d + ", clientVersion=" + this.f72931e + ", isWXOnline=" + this.f72932f + ", canSendXWechatOpenRequest=" + this.f72933g + ", canSendHandoffOpenRequest=" + this.f72934h + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f72930d);
        parcel.writeInt(this.f72931e);
        parcel.writeByte(this.f72932f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f72933g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f72934h ? (byte) 1 : (byte) 0);
    }

    public GetOnLineInfoInfoResult(Parcel parcel) {
        this.f72930d = -1;
        this.f72931e = 0;
        this.f72932f = false;
        this.f72933g = false;
        this.f72934h = false;
        this.f72930d = parcel.readInt();
        this.f72931e = parcel.readInt();
        this.f72932f = parcel.readByte() != 0;
        this.f72933g = parcel.readByte() != 0;
        this.f72934h = parcel.readByte() != 0;
    }
}
