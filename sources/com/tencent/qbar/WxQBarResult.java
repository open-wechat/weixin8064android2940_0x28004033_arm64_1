package com.tencent.qbar;

import android.os.Parcel;
import android.os.Parcelable;
import gc5.u0;
import gc5.z;

/* loaded from: classes13.dex */
public class WxQBarResult extends z implements Parcelable {
    public static final Parcelable.Creator<WxQBarResult> CREATOR = new u0();

    /* renamed from: m, reason: collision with root package name */
    public int f201866m;

    /* renamed from: n, reason: collision with root package name */
    public int f201867n;

    /* renamed from: o, reason: collision with root package name */
    public WxQBarPoint f201868o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f201869p;

    public WxQBarResult(int i16, String str, String str2, byte[] bArr, String str3, int i17) {
        this.f201866m = 0;
        this.f201867n = 0;
        this.f201869p = false;
        this.f237463d = i16;
        this.f237464e = str;
        this.f237465f = str2;
        this.f237466g = bArr;
        this.f237467h = str3;
        this.f237468i = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f237463d);
        parcel.writeString(this.f237464e);
        parcel.writeString(this.f237465f);
        parcel.writeByteArray(this.f237466g);
        parcel.writeString(this.f237467h);
        parcel.writeInt(this.f201866m);
        parcel.writeParcelable(this.f201868o, i16);
        parcel.writeInt(this.f237468i);
        parcel.writeInt(this.f201867n);
        parcel.writeInt(this.f201869p ? 1 : 0);
    }

    public WxQBarResult(Parcel parcel) {
        this.f201866m = 0;
        this.f201867n = 0;
        this.f201869p = false;
        this.f237463d = parcel.readInt();
        this.f237464e = parcel.readString();
        this.f237465f = parcel.readString();
        parcel.readByteArray(this.f237466g);
        this.f237467h = parcel.readString();
        this.f201866m = parcel.readInt();
        this.f201868o = (WxQBarPoint) parcel.readParcelable(WxQBarPoint.class.getClassLoader());
        this.f237468i = parcel.readInt();
        this.f201867n = parcel.readInt();
        this.f201869p = parcel.readByte() != 0;
    }
}
