package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.t4;

/* loaded from: classes8.dex */
public class WxaAttributes$WxaDynamicInfo$Setting implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$WxaDynamicInfo$Setting> CREATOR = new t4();
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public boolean F;
    public boolean G;
    public int H;
    public long I;

    /* renamed from: J */
    public long f72987J;
    public long K;
    public long L;
    public byte[] M;
    public long N;
    public String P;

    /* renamed from: d */
    public int f72988d;

    /* renamed from: e */
    public int f72989e;

    /* renamed from: f */
    public int f72990f;

    /* renamed from: g */
    public int f72991g;

    /* renamed from: h */
    public int f72992h;

    /* renamed from: i */
    public int f72993i;

    /* renamed from: m */
    public int f72994m;

    /* renamed from: n */
    public int f72995n;

    /* renamed from: o */
    public int f72996o;

    /* renamed from: p */
    public int f72997p;

    /* renamed from: q */
    public boolean f72998q;

    /* renamed from: r */
    public boolean f72999r;

    /* renamed from: s */
    public int f73000s;

    /* renamed from: t */
    public int f73001t;

    /* renamed from: u */
    public int f73002u;

    /* renamed from: v */
    public boolean f73003v;

    /* renamed from: w */
    public int f73004w;

    /* renamed from: x */
    public int f73005x;

    /* renamed from: y */
    public boolean f73006y;

    /* renamed from: z */
    public boolean f73007z;

    public WxaAttributes$WxaDynamicInfo$Setting(Parcel parcel) {
        this.f72988d = parcel.readInt();
        this.f72989e = parcel.readInt();
        this.f72990f = parcel.readInt();
        this.f72991g = parcel.readInt();
        this.f72992h = parcel.readInt();
        this.f72993i = parcel.readInt();
        this.f72994m = parcel.readInt();
        this.f72995n = parcel.readInt();
        this.f72996o = parcel.readInt();
        this.f72997p = parcel.readInt();
        this.f72998q = parcel.readByte() != 0;
        this.f72999r = parcel.readByte() != 0;
        this.f73000s = parcel.readInt();
        this.f73001t = parcel.readInt();
        this.f73002u = parcel.readInt();
        this.f73003v = parcel.readByte() != 0;
        this.f73004w = parcel.readInt();
        this.f73005x = parcel.readInt();
        this.f73006y = parcel.readByte() != 0;
        this.f73007z = parcel.readByte() != 0;
        this.B = parcel.readByte() != 0;
        this.C = parcel.readInt();
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        this.F = parcel.readByte() != 0;
        this.G = parcel.readByte() != 0;
        this.H = parcel.readInt();
        this.I = parcel.readLong();
        this.f72987J = parcel.readLong();
        this.K = parcel.readLong();
        this.L = parcel.readLong();
        this.M = parcel.createByteArray();
        this.N = parcel.readLong();
        this.P = parcel.readString();
        this.A = parcel.readByte() != 0;
    }

    /* renamed from: a */
    public WxaAttributes$WxaDynamicInfo$Setting clone() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        try {
            return CREATOR.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f72988d);
        parcel.writeInt(this.f72989e);
        parcel.writeInt(this.f72990f);
        parcel.writeInt(this.f72991g);
        parcel.writeInt(this.f72992h);
        parcel.writeInt(this.f72993i);
        parcel.writeInt(this.f72994m);
        parcel.writeInt(this.f72995n);
        parcel.writeInt(this.f72996o);
        parcel.writeInt(this.f72997p);
        parcel.writeByte(this.f72998q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f72999r ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f73000s);
        parcel.writeInt(this.f73001t);
        parcel.writeInt(this.f73002u);
        parcel.writeByte(this.f73003v ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f73004w);
        parcel.writeInt(this.f73005x);
        parcel.writeByte(this.f73006y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f73007z ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.B ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.G ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.H);
        parcel.writeLong(this.I);
        parcel.writeLong(this.f72987J);
        parcel.writeLong(this.K);
        parcel.writeLong(this.L);
        parcel.writeByteArray(this.M);
        parcel.writeLong(this.N);
        parcel.writeString(this.P);
        parcel.writeByte(this.A ? (byte) 1 : (byte) 0);
    }
}
