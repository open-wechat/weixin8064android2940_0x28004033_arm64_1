package com.tencent.mm.plugin.music.cache.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import z93.a;

/* loaded from: classes6.dex */
public class IPCAudioParamRequest implements Parcelable {
    public static final Parcelable.Creator<IPCAudioParamRequest> CREATOR = new a();

    /* renamed from: d */
    public String f141802d;

    /* renamed from: e */
    public int f141803e;

    /* renamed from: f */
    public String f141804f;

    /* renamed from: g */
    public byte[] f141805g;

    public IPCAudioParamRequest() {
        this.f141802d = "";
        this.f141803e = 0;
        this.f141804f = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f141802d);
        parcel.writeInt(this.f141803e);
        parcel.writeString(this.f141804f);
        byte[] bArr = this.f141805g;
        if (bArr == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(this.f141805g);
        }
    }

    public IPCAudioParamRequest(Parcel parcel) {
        this.f141802d = "";
        this.f141803e = 0;
        this.f141804f = "";
        this.f141802d = parcel.readString();
        this.f141803e = parcel.readInt();
        this.f141804f = parcel.readString();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            this.f141805g = bArr;
            parcel.readByteArray(bArr);
        }
    }
}
