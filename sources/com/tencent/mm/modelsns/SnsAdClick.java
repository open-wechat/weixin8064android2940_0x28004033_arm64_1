package com.tencent.mm.modelsns;

import android.os.Parcel;
import android.os.Parcelable;
import tv0.c;

/* loaded from: classes4.dex */
public class SnsAdClick implements Parcelable {
    public static final Parcelable.Creator<SnsAdClick> CREATOR = new c();

    /* renamed from: d */
    public int f67320d;

    /* renamed from: e */
    public int f67321e;

    /* renamed from: f */
    public long f67322f;

    /* renamed from: g */
    public int f67323g;

    /* renamed from: h */
    public int f67324h;

    /* renamed from: i */
    public long f67325i;

    /* renamed from: m */
    public int f67326m;

    /* renamed from: n */
    public int f67327n;

    /* renamed from: o */
    public long f67328o;

    /* renamed from: p */
    public long f67329p;

    /* renamed from: q */
    public final int f67330q;

    /* renamed from: r */
    public long f67331r;

    /* renamed from: s */
    public long f67332s;

    /* renamed from: t */
    public int f67333t;

    /* renamed from: u */
    public String f67334u;

    public SnsAdClick() {
        this.f67321e = 0;
        this.f67323g = 0;
        this.f67324h = 0;
        this.f67325i = 0L;
        this.f67326m = 0;
        this.f67327n = 0;
        this.f67328o = 0L;
        this.f67329p = 0L;
        this.f67330q = 0;
        this.f67331r = 0L;
        this.f67332s = 0L;
        this.f67333t = 0;
        this.f67334u = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f67320d);
        parcel.writeInt(this.f67321e);
        parcel.writeLong(this.f67322f);
        parcel.writeInt(this.f67323g);
        parcel.writeInt(this.f67324h);
        parcel.writeInt(this.f67326m);
        parcel.writeInt(this.f67327n);
        parcel.writeLong(this.f67325i);
        parcel.writeLong(this.f67329p);
        parcel.writeLong(this.f67331r);
        parcel.writeLong(this.f67332s);
        parcel.writeInt(this.f67333t);
        parcel.writeString(this.f67334u);
    }

    public SnsAdClick(int i16, int i17, long j16, int i18, int i19) {
        this(i16, i17, j16, i18, i19, 0, 0, 0);
    }

    public SnsAdClick(int i16, int i17, long j16, int i18, int i19, int i26) {
        this(i16, i17, j16, i18, i19, 0, 0, i26);
    }

    public SnsAdClick(int i16, int i17, long j16, int i18, int i19, int i26, int i27, int i28) {
        this.f67325i = 0L;
        this.f67328o = 0L;
        this.f67329p = 0L;
        this.f67330q = 0;
        this.f67331r = 0L;
        this.f67332s = 0L;
        this.f67333t = 0;
        this.f67334u = "";
        this.f67320d = i16;
        this.f67321e = i17;
        this.f67322f = j16;
        this.f67323g = i18;
        this.f67324h = i19;
        this.f67326m = i26;
        this.f67327n = i27;
        this.f67330q = i28;
        this.f67325i = System.currentTimeMillis();
    }
}
