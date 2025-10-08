package com.tencent.mm.plugin.wallet_core.model;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import gl.nb;
import ht4.e0;

/* loaded from: classes10.dex */
public class BankcardScene extends nb implements Parcelable {
    public final String F2;
    public final String G2;
    public final String H2;
    public final String I2;
    public final String J2;
    public final String K2;
    public final double L2;
    public final String M2;
    public final double N2;
    public final String O2;
    public final String P2;
    public final String Q2;
    public final String R2;
    public final String S2;
    public final rf4.f T2;
    public final int U2;
    public final String V2;
    public final boolean W2;
    public final rf4.k X2;
    public final long Y2;
    public final long Z2;

    /* renamed from: a3, reason: collision with root package name */
    public final long f169564a3;

    /* renamed from: b3, reason: collision with root package name */
    public final String f169565b3;

    /* renamed from: c3, reason: collision with root package name */
    public final int f169566c3;

    /* renamed from: d3, reason: collision with root package name */
    public final int f169567d3;

    /* renamed from: e3, reason: collision with root package name */
    public final String f169568e3;

    /* renamed from: f3, reason: collision with root package name */
    public final String f169569f3;

    /* renamed from: g3, reason: collision with root package name */
    public final int f169570g3;

    /* renamed from: h3, reason: collision with root package name */
    public final String f169571h3;

    /* renamed from: i3, reason: collision with root package name */
    public final long f169572i3;

    /* renamed from: j3, reason: collision with root package name */
    public final String f169573j3;

    /* renamed from: k3, reason: collision with root package name */
    public final String f169574k3;

    /* renamed from: l3, reason: collision with root package name */
    public final String f169575l3;

    /* renamed from: m3, reason: collision with root package name */
    public final String f169576m3;

    /* renamed from: n3, reason: collision with root package name */
    public final String f169577n3;

    /* renamed from: o3, reason: collision with root package name */
    public static final e0 f169563o3 = nb.initAutoDBInfo(BankcardScene.class);
    public static final Parcelable.Creator<BankcardScene> CREATOR = new rf4.j();

    public BankcardScene() {
        this.K2 = null;
        this.V2 = null;
        this.W2 = false;
    }

    @Override // gl.nb, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
    }

    @Override // gl.nb, ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValuesConvertTo = super.convertTo();
        contentValuesConvertTo.remove("fakePk");
        return contentValuesConvertTo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // gl.nb, ht4.f0
    public e0 getDBInfo() {
        return f169563o3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.field_bankName);
        parcel.writeString(this.field_desc);
        parcel.writeString(this.field_bankcardType);
        parcel.writeString(this.field_bindSerial);
        parcel.writeInt(this.field_cardType);
        parcel.writeInt(this.W2 ? 1 : 0);
        parcel.writeString(this.field_mobile);
        parcel.writeDouble(this.field_onceQuotaKind);
        parcel.writeDouble(this.field_onceQuotaVirtual);
        parcel.writeDouble(this.field_dayQuotaKind);
        parcel.writeDouble(this.field_dayQuotaVirtual);
        parcel.writeString(this.field_bankcardTail);
        parcel.writeString(this.field_bankPhone);
        parcel.writeInt(this.field_bankcardTag);
        parcel.writeInt(this.field_bankcardState);
        parcel.writeString(this.K2);
        parcel.writeInt(this.U2);
        parcel.writeString(this.V2);
        parcel.writeInt(this.field_bankcardClientType);
        parcel.writeString(this.field_ext_msg);
        parcel.writeInt(this.field_support_micropay ? 1 : 0);
        parcel.writeString(this.field_arrive_type);
        parcel.writeDouble(this.field_fetch_charge_rate);
        parcel.writeDouble(this.field_full_fetch_charge_fee);
        parcel.writeString(this.field_no_micro_word);
        parcel.writeString(this.field_card_bottom_wording);
        parcel.writeString(this.f169565b3);
        parcel.writeLong(this.Y2);
        parcel.writeLong(this.f169564a3);
        parcel.writeLong(this.Z2);
        parcel.writeInt(this.f169566c3);
        parcel.writeInt(this.f169570g3);
        parcel.writeInt(this.f169567d3);
        parcel.writeString(this.f169568e3);
        parcel.writeString(this.f169569f3);
        parcel.writeString(this.f169571h3);
        parcel.writeLong(this.f169572i3);
        parcel.writeString(this.f169573j3);
        parcel.writeString(this.f169574k3);
        parcel.writeString(this.f169575l3);
        parcel.writeString(this.f169576m3);
        parcel.writeString(this.f169577n3);
    }

    public BankcardScene(String str, String str2, String str3, String str4, String str5, String str6, double d16, String str7, double d17, String str8, String str9, String str10, String str11, String str12, rf4.f fVar, int i16, String str13, boolean z16, rf4.k kVar, long j16, long j17, long j18, String str14, int i17, int i18, String str15, String str16, int i19, String str17, long j19, String str18, String str19, String str20, String str21, String str22) {
        this.K2 = null;
        this.V2 = null;
        this.W2 = false;
        this.F2 = str;
        this.G2 = str2;
        this.H2 = str3;
        this.I2 = str4;
        this.J2 = str5;
        this.K2 = str6;
        this.L2 = d16;
        this.M2 = str7;
        this.N2 = d17;
        this.O2 = str8;
        this.P2 = str9;
        this.Q2 = str10;
        this.R2 = str11;
        this.S2 = str12;
        this.T2 = fVar;
        this.U2 = i16;
        this.V2 = str13;
        this.W2 = z16;
        this.X2 = kVar;
        this.Y2 = j16;
        this.Z2 = j17;
        this.f169564a3 = j18;
        this.f169565b3 = str14;
        this.f169566c3 = i17;
        this.f169567d3 = i18;
        this.f169568e3 = str15;
        this.f169569f3 = str16;
        this.f169570g3 = i19;
        this.f169571h3 = str17;
        this.f169572i3 = j19;
        this.f169573j3 = str18;
        this.f169574k3 = str19;
        this.f169575l3 = str20;
        this.f169576m3 = str21;
        this.f169577n3 = str22;
    }

    public BankcardScene(Parcel parcel) {
        this.K2 = null;
        this.V2 = null;
        this.W2 = false;
        this.field_bankName = parcel.readString();
        this.field_desc = parcel.readString();
        this.field_bankcardType = parcel.readString();
        this.field_bindSerial = parcel.readString();
        this.field_cardType = parcel.readInt();
        this.W2 = parcel.readInt() == 1;
        this.field_mobile = parcel.readString();
        this.field_onceQuotaKind = parcel.readDouble();
        this.field_onceQuotaVirtual = parcel.readDouble();
        this.field_dayQuotaKind = parcel.readDouble();
        this.field_dayQuotaVirtual = parcel.readDouble();
        this.field_bankcardTail = parcel.readString();
        this.field_bankPhone = parcel.readString();
        this.field_bankcardTag = parcel.readInt();
        this.field_bankcardState = parcel.readInt();
        this.K2 = parcel.readString();
        this.U2 = parcel.readInt();
        this.V2 = parcel.readString();
        this.field_bankcardClientType = parcel.readInt();
        this.field_ext_msg = parcel.readString();
        this.field_support_micropay = parcel.readInt() == 1;
        this.field_arrive_type = parcel.readString();
        this.field_fetch_charge_rate = parcel.readDouble();
        this.field_full_fetch_charge_fee = parcel.readDouble();
        this.field_no_micro_word = parcel.readString();
        this.field_card_bottom_wording = parcel.readString();
        this.f169565b3 = parcel.readString();
        this.Y2 = parcel.readLong();
        this.f169564a3 = parcel.readLong();
        this.Z2 = parcel.readLong();
        this.f169566c3 = parcel.readInt();
        this.f169570g3 = parcel.readInt();
        this.f169567d3 = parcel.readInt();
        this.f169568e3 = parcel.readString();
        this.f169569f3 = parcel.readString();
        this.f169571h3 = parcel.readString();
        this.f169572i3 = parcel.readLong();
        this.f169573j3 = parcel.readString();
        this.f169574k3 = parcel.readString();
        this.f169575l3 = parcel.readString();
        this.f169576m3 = parcel.readString();
        this.f169577n3 = parcel.readString();
    }
}
