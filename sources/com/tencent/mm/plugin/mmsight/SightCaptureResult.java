package com.tencent.mm.plugin.mmsight;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import s63.e;
import wn4.b;
import wq4.e74;

/* loaded from: classes4.dex */
public class SightCaptureResult implements Parcelable {
    public static final Parcelable.Creator<SightCaptureResult> CREATOR = new e();

    /* renamed from: d, reason: collision with root package name */
    public boolean f140003d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f140004e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f140005f;

    /* renamed from: g, reason: collision with root package name */
    public final String f140006g;

    /* renamed from: h, reason: collision with root package name */
    public final String f140007h;

    /* renamed from: i, reason: collision with root package name */
    public String f140008i;

    /* renamed from: m, reason: collision with root package name */
    public final String f140009m;

    /* renamed from: n, reason: collision with root package name */
    public final int f140010n;

    /* renamed from: o, reason: collision with root package name */
    public final e74 f140011o;

    /* renamed from: p, reason: collision with root package name */
    public String f140012p;

    /* renamed from: q, reason: collision with root package name */
    public b f140013q;

    public SightCaptureResult(boolean z16, String str, String str2, String str3, String str4, int i16, e74 e74Var) {
        this.f140003d = false;
        this.f140004e = false;
        this.f140005f = true;
        this.f140006g = "";
        this.f140007h = "";
        this.f140008i = "";
        this.f140009m = "";
        this.f140010n = 0;
        this.f140011o = new e74();
        this.f140012p = "";
        this.f140013q = null;
        this.f140005f = z16;
        this.f140006g = str;
        this.f140007h = str2;
        this.f140008i = str3;
        this.f140010n = i16;
        this.f140011o = e74Var;
        this.f140009m = str4;
        this.f140003d = true;
        this.f140004e = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f140003d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f140004e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f140005f ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f140006g);
        parcel.writeString(this.f140007h);
        parcel.writeString(this.f140008i);
        parcel.writeString(this.f140009m);
        parcel.writeInt(this.f140010n);
        parcel.writeString(this.f140012p);
        try {
            byte[] byteArray = this.f140011o.toByteArray();
            parcel.writeInt(byteArray.length);
            parcel.writeByteArray(byteArray);
        } catch (Exception unused) {
            m2.e("MicroMsg.SightCaptureResult", "write ext info error", null);
        }
    }

    public SightCaptureResult(boolean z16, String str) {
        this.f140003d = false;
        this.f140004e = false;
        this.f140005f = true;
        this.f140006g = "";
        this.f140007h = "";
        this.f140008i = "";
        this.f140009m = "";
        this.f140010n = 0;
        this.f140011o = new e74();
        this.f140013q = null;
        this.f140005f = z16;
        this.f140012p = str;
        this.f140003d = false;
        this.f140004e = true;
    }

    public SightCaptureResult(Parcel parcel) {
        this.f140003d = false;
        this.f140004e = false;
        this.f140005f = true;
        this.f140006g = "";
        this.f140007h = "";
        this.f140008i = "";
        this.f140009m = "";
        this.f140010n = 0;
        this.f140011o = new e74();
        this.f140012p = "";
        this.f140013q = null;
        this.f140003d = parcel.readByte() != 0;
        this.f140004e = parcel.readByte() != 0;
        this.f140005f = parcel.readByte() != 0;
        this.f140006g = parcel.readString();
        this.f140007h = parcel.readString();
        this.f140008i = parcel.readString();
        this.f140009m = parcel.readString();
        this.f140010n = parcel.readInt();
        this.f140012p = parcel.readString();
        try {
            byte[] bArr = new byte[parcel.readInt()];
            parcel.readByteArray(bArr);
            e74 e74Var = new e74();
            this.f140011o = e74Var;
            e74Var.parseFrom(bArr);
        } catch (Exception e16) {
            m2.e("MicroMsg.SightCaptureResult", "read ext info error: %s", e16.getMessage());
        }
    }
}
