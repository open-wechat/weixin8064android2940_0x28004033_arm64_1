package com.tencent.mm.plugin.music.cache.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import iv0.v;
import z93.b;

/* loaded from: classes6.dex */
public class IPCAudioParamResponse implements Parcelable {
    public static final Parcelable.Creator<IPCAudioParamResponse> CREATOR = new b();

    /* renamed from: d */
    public final String f141806d;

    /* renamed from: e */
    public final String f141807e;

    /* renamed from: f */
    public final String f141808f;

    /* renamed from: g */
    public final String f141809g;

    /* renamed from: h */
    public final int f141810h;

    /* renamed from: i */
    public final byte[] f141811i;

    /* renamed from: m */
    public final int f141812m;

    public IPCAudioParamResponse(v vVar) {
        this.f141806d = vVar.f272630a;
        this.f141807e = vVar.f272631b;
        this.f141808f = vVar.f272632c;
        this.f141810h = vVar.f272634e;
        this.f141809g = vVar.f272635f;
        this.f141811i = vVar.f272633d;
        this.f141812m = vVar.f272636g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f141806d);
        parcel.writeString(this.f141807e);
        parcel.writeString(this.f141808f);
        parcel.writeString(this.f141809g);
        parcel.writeInt(this.f141810h);
        parcel.writeInt(this.f141812m);
        byte[] bArr = this.f141811i;
        if (bArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    public IPCAudioParamResponse(Parcel parcel) {
        this.f141806d = parcel.readString();
        this.f141807e = parcel.readString();
        this.f141808f = parcel.readString();
        this.f141809g = parcel.readString();
        this.f141810h = parcel.readInt();
        this.f141812m = parcel.readInt();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            this.f141811i = bArr;
            parcel.readByteArray(bArr);
        }
    }
}
