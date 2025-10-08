package com.tencent.mm.plugin.wallet.api;

import android.os.Parcel;
import android.os.Parcelable;
import ge4.d;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet/api/LuckyMoneyNewYearStateInfo;", "Landroid/os/Parcelable;", "CREATOR", "ge4/d", "wallet-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LuckyMoneyNewYearStateInfo implements Parcelable {
    public static final d CREATOR = new d(null);

    /* renamed from: d */
    public final String f167530d;

    /* renamed from: e */
    public final String f167531e;

    /* renamed from: f */
    public final boolean f167532f;

    /* renamed from: g */
    public final boolean f167533g;

    /* renamed from: h */
    public long f167534h;

    /* renamed from: i */
    public String f167535i;

    /* renamed from: m */
    public String f167536m;

    /* renamed from: n */
    public final boolean f167537n;

    /* renamed from: o */
    public final String f167538o;

    /* renamed from: p */
    public final String f167539p;

    /* renamed from: q */
    public final String f167540q;

    /* renamed from: r */
    public final int f167541r;

    /* renamed from: s */
    public final int f167542s;

    /* renamed from: t */
    public final String f167543t;

    public LuckyMoneyNewYearStateInfo() {
        this.f167530d = "";
        this.f167531e = "";
        this.f167535i = "";
        this.f167536m = "";
        this.f167538o = "";
        this.f167539p = "";
        this.f167540q = "";
        this.f167543t = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f167530d);
        parcel.writeString(this.f167531e);
        parcel.writeByte(this.f167532f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f167533g ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f167534h);
        parcel.writeString(this.f167535i);
        parcel.writeString(this.f167536m);
        parcel.writeByte(this.f167537n ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f167538o);
        parcel.writeString(this.f167539p);
        parcel.writeString(this.f167540q);
        parcel.writeInt(this.f167541r);
        parcel.writeInt(this.f167542s);
        parcel.writeString(this.f167543t);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LuckyMoneyNewYearStateInfo(Parcel parcel) {
        this();
        o.g(parcel, "parcel");
        String string = parcel.readString();
        this.f167530d = string == null ? "" : string;
        String string2 = parcel.readString();
        this.f167531e = string2 == null ? "" : string2;
        this.f167532f = parcel.readByte() != 0;
        this.f167533g = parcel.readByte() != 0;
        this.f167534h = parcel.readLong();
        String string3 = parcel.readString();
        this.f167535i = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.f167536m = string4 == null ? "" : string4;
        this.f167537n = parcel.readByte() != 0;
        String string5 = parcel.readString();
        this.f167538o = string5 == null ? "" : string5;
        String string6 = parcel.readString();
        this.f167539p = string6 == null ? "" : string6;
        String string7 = parcel.readString();
        this.f167540q = string7 == null ? "" : string7;
        this.f167541r = parcel.readInt();
        this.f167542s = parcel.readInt();
        String string8 = parcel.readString();
        this.f167543t = string8 != null ? string8 : "";
    }
}
