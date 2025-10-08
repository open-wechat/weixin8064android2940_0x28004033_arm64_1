package com.tencent.mm.plugin.recharge.model;

import android.os.Parcel;
import android.os.Parcelable;
import ih3.c;

/* loaded from: classes13.dex */
public class MallRechargeProduct implements Parcelable {
    public static final Parcelable.Creator<MallRechargeProduct> CREATOR = new c();

    /* renamed from: d */
    public String f145854d;

    /* renamed from: e */
    public String f145855e;

    /* renamed from: f */
    public String f145856f;

    /* renamed from: g */
    public String f145857g;

    /* renamed from: h */
    public String f145858h;

    /* renamed from: i */
    public float f145859i;

    /* renamed from: m */
    public float f145860m;

    /* renamed from: n */
    public boolean f145861n;

    /* renamed from: o */
    public int f145862o;

    /* renamed from: p */
    public int f145863p;

    /* renamed from: q */
    public boolean f145864q;

    /* renamed from: r */
    public int f145865r;

    /* renamed from: s */
    public final boolean f145866s;

    public MallRechargeProduct(boolean z16) {
        this.f145859i = 0.0f;
        this.f145860m = 0.0f;
        this.f145866s = z16;
    }

    public boolean a() {
        return !this.f145861n || this.f145862o > 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f145854d);
        parcel.writeString(this.f145855e);
        parcel.writeString(this.f145856f);
        parcel.writeString(this.f145857g);
        parcel.writeString(this.f145858h);
        parcel.writeFloat(this.f145859i);
        parcel.writeFloat(this.f145860m);
        parcel.writeInt(this.f145861n ? 1 : 0);
        parcel.writeInt(this.f145862o);
        parcel.writeInt(this.f145863p);
        parcel.writeInt(this.f145864q ? 1 : 0);
        parcel.writeInt(this.f145866s ? 1 : 0);
        parcel.writeInt(this.f145865r);
    }

    public MallRechargeProduct(Parcel parcel) {
        this.f145859i = 0.0f;
        this.f145860m = 0.0f;
        this.f145854d = parcel.readString();
        this.f145855e = parcel.readString();
        this.f145856f = parcel.readString();
        this.f145857g = parcel.readString();
        this.f145858h = parcel.readString();
        this.f145859i = parcel.readFloat();
        this.f145860m = parcel.readFloat();
        this.f145861n = parcel.readInt() == 1;
        this.f145862o = parcel.readInt();
        this.f145863p = parcel.readInt();
        this.f145864q = parcel.readInt() == 1;
        this.f145866s = parcel.readInt() == 1;
        this.f145865r = parcel.readInt();
    }
}
