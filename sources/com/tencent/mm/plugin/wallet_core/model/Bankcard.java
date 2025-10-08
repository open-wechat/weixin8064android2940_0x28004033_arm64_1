package com.tencent.mm.plugin.wallet_core.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.R;
import gl.mb;
import ht4.e0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class Bankcard extends mb implements Parcelable {
    public String B2;
    public String C2;
    public final String D2;
    public final String E2;
    public String F2;
    public String G2;
    public double H2;
    public String I2;
    public double J2;
    public String K2;
    public String L2;
    public String M2;
    public String N2;
    public String O2;
    public final rf4.f P2;
    public int Q2;
    public String R2;
    public boolean S2;
    public rf4.k T2;
    public long U2;
    public long V2;
    public long W2;
    public String X2;
    public int Y2;
    public int Z2;

    /* renamed from: a3 */
    public String f169544a3;

    /* renamed from: b3 */
    public String f169545b3;

    /* renamed from: c3 */
    public int f169546c3;

    /* renamed from: d3 */
    public String f169547d3;

    /* renamed from: e3 */
    public long f169548e3;

    /* renamed from: f3 */
    public String f169549f3;

    /* renamed from: g3 */
    public String f169550g3;

    /* renamed from: h3 */
    public String f169551h3;

    /* renamed from: i3 */
    public String f169552i3;

    /* renamed from: j3 */
    public String f169553j3;

    /* renamed from: k3 */
    public String f169554k3;

    /* renamed from: l3 */
    public String f169555l3;

    /* renamed from: m3 */
    public String f169556m3;

    /* renamed from: n3 */
    public ArrayList f169557n3;

    /* renamed from: o3 */
    public String f169558o3;

    /* renamed from: p3 */
    public String f169559p3;

    /* renamed from: q3 */
    public int f169560q3;

    /* renamed from: r3 */
    public String f169561r3;

    /* renamed from: s3 */
    public ArrayList f169562s3;

    /* renamed from: t3 */
    public static final e0 f169543t3 = mb.initAutoDBInfo(Bankcard.class);
    public static final Parcelable.Creator<Bankcard> CREATOR = new rf4.h();

    public Bankcard() {
        this.G2 = null;
        this.R2 = null;
        this.S2 = false;
        this.f169557n3 = new ArrayList();
        this.f169562s3 = new ArrayList();
    }

    public static String D0(Context context, int i16) {
        switch (i16) {
            case 1:
                return context.getString(R.string.kv5);
            case 2:
                return context.getString(R.string.kva);
            case 3:
                return context.getString(R.string.kvf);
            case 4:
                return context.getString(R.string.kv7);
            case 5:
                return context.getString(R.string.kv3);
            case 6:
                return context.getString(R.string.kv9);
            case 7:
                return context.getString(R.string.kvd);
            default:
                return context.getString(R.string.kvb);
        }
    }

    public boolean E0() {
        return (this.field_cardType & 8) > 0;
    }

    public boolean F0() {
        return (this.field_cardType & 2) > 0;
    }

    public boolean G0() {
        return (this.field_cardType & 1) <= 0;
    }

    public boolean I0() {
        return (this.field_cardType & 256) > 0;
    }

    public boolean J0() {
        return (this.field_cardType & 128) > 0;
    }

    public boolean K0() {
        return (this.field_cardType & 64) > 0;
    }

    public boolean L0() {
        return (this.field_cardType & 4) > 0;
    }

    @Override // gl.mb, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // gl.mb, ht4.f0
    public e0 getDBInfo() {
        return f169543t3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.field_bankName);
        parcel.writeString(this.field_desc);
        parcel.writeString(this.field_bankcardType);
        parcel.writeString(this.field_bindSerial);
        parcel.writeInt(this.field_defaultCardState);
        parcel.writeInt(this.field_cardType);
        parcel.writeInt(this.S2 ? 1 : 0);
        parcel.writeString(this.field_mobile);
        parcel.writeDouble(this.field_onceQuotaKind);
        parcel.writeDouble(this.field_onceQuotaVirtual);
        parcel.writeDouble(this.field_dayQuotaKind);
        parcel.writeDouble(this.field_dayQuotaVirtual);
        parcel.writeString(this.field_bankcardTail);
        parcel.writeString(this.field_bankPhone);
        parcel.writeInt(this.field_bankcardTag);
        parcel.writeInt(this.field_bankcardState);
        parcel.writeString(this.G2);
        parcel.writeInt(this.Q2);
        parcel.writeString(this.R2);
        parcel.writeInt(this.field_bankcardClientType);
        parcel.writeString(this.field_ext_msg);
        parcel.writeInt(this.field_support_micropay ? 1 : 0);
        parcel.writeString(this.field_arrive_type);
        parcel.writeDouble(this.field_fetch_charge_rate);
        parcel.writeDouble(this.field_full_fetch_charge_fee);
        parcel.writeString(this.field_no_micro_word);
        parcel.writeString(this.field_card_bottom_wording);
        parcel.writeString(this.X2);
        parcel.writeLong(this.U2);
        parcel.writeLong(this.W2);
        parcel.writeLong(this.V2);
        parcel.writeInt(this.Y2);
        parcel.writeInt(this.f169546c3);
        parcel.writeInt(this.Z2);
        parcel.writeString(this.f169544a3);
        parcel.writeString(this.f169545b3);
        parcel.writeString(this.f169547d3);
        parcel.writeLong(this.f169548e3);
        parcel.writeString(this.f169549f3);
        parcel.writeString(this.f169550g3);
        parcel.writeString(this.f169551h3);
        parcel.writeString(this.f169552i3);
        parcel.writeString(this.f169553j3);
        parcel.writeString(this.f169554k3);
        parcel.writeString(this.f169555l3);
        parcel.writeString(this.f169556m3);
        parcel.writeStringList(this.f169557n3);
        parcel.writeString(this.f169558o3);
        parcel.writeString(this.f169559p3);
        parcel.writeInt(this.f169560q3);
        parcel.writeString(this.f169561r3);
        parcel.writeStringList(this.f169562s3);
    }

    public int y0(int i16, Orders orders) {
        int i17 = this.field_bankcardState;
        if (i17 != 0) {
            return i17;
        }
        if (orders == null || !orders.f169643e.equals(this.G2)) {
            return !((i16 & this.field_bankcardTag) > 0) ? G0() ? 5 : 6 : (orders == null || orders.H.isEmpty() || orders.H.contains(this.field_bankcardType)) ? 0 : 7;
        }
        return 4;
    }

    public Bankcard(int i16) {
        this.G2 = null;
        this.R2 = null;
        this.S2 = false;
        this.f169557n3 = new ArrayList();
        this.f169562s3 = new ArrayList();
        this.field_bankcardTag = i16;
    }

    public Bankcard(String str, String str2, String str3, String str4, String str5, String str6, double d16, String str7, double d17, String str8, String str9, String str10, String str11, String str12, rf4.f fVar, int i16, String str13, boolean z16, rf4.k kVar, long j16, long j17, long j18, String str14, int i17, int i18, String str15, String str16, int i19, String str17, long j19, String str18, String str19, String str20, String str21, String str22) {
        this.G2 = null;
        this.R2 = null;
        this.S2 = false;
        this.f169557n3 = new ArrayList();
        this.f169562s3 = new ArrayList();
        this.B2 = str;
        this.C2 = str2;
        this.D2 = str3;
        this.E2 = str4;
        this.F2 = str5;
        this.G2 = str6;
        this.H2 = d16;
        this.I2 = str7;
        this.J2 = d17;
        this.K2 = str8;
        this.L2 = str9;
        this.M2 = str10;
        this.N2 = str11;
        this.O2 = str12;
        this.P2 = fVar;
        this.Q2 = i16;
        this.R2 = str13;
        this.S2 = z16;
        this.T2 = kVar;
        this.U2 = j16;
        this.V2 = j17;
        this.W2 = j18;
        this.X2 = str14;
        this.Y2 = i17;
        this.Z2 = i18;
        this.f169544a3 = str15;
        this.f169545b3 = str16;
        this.f169546c3 = i19;
        this.f169547d3 = str17;
        this.f169548e3 = j19;
        this.f169549f3 = str18;
        this.f169550g3 = str19;
        this.f169551h3 = str20;
        this.f169552i3 = str21;
        this.f169553j3 = str22;
    }

    public Bankcard(Parcel parcel) {
        this.G2 = null;
        this.R2 = null;
        this.S2 = false;
        this.f169557n3 = new ArrayList();
        this.f169562s3 = new ArrayList();
        this.field_bankName = parcel.readString();
        this.field_desc = parcel.readString();
        this.field_bankcardType = parcel.readString();
        this.field_bindSerial = parcel.readString();
        this.field_defaultCardState = parcel.readInt();
        this.field_cardType = parcel.readInt();
        this.S2 = parcel.readInt() == 1;
        this.field_mobile = parcel.readString();
        this.field_onceQuotaKind = parcel.readDouble();
        this.field_onceQuotaVirtual = parcel.readDouble();
        this.field_dayQuotaKind = parcel.readDouble();
        this.field_dayQuotaVirtual = parcel.readDouble();
        this.field_bankcardTail = parcel.readString();
        this.field_bankPhone = parcel.readString();
        this.field_bankcardTag = parcel.readInt();
        this.field_bankcardState = parcel.readInt();
        this.G2 = parcel.readString();
        this.Q2 = parcel.readInt();
        this.R2 = parcel.readString();
        this.field_bankcardClientType = parcel.readInt();
        this.field_ext_msg = parcel.readString();
        this.field_support_micropay = parcel.readInt() == 1;
        this.field_arrive_type = parcel.readString();
        this.field_fetch_charge_rate = parcel.readDouble();
        this.field_full_fetch_charge_fee = parcel.readDouble();
        this.field_no_micro_word = parcel.readString();
        this.field_card_bottom_wording = parcel.readString();
        this.X2 = parcel.readString();
        this.U2 = parcel.readLong();
        this.W2 = parcel.readLong();
        this.V2 = parcel.readLong();
        this.Y2 = parcel.readInt();
        this.f169546c3 = parcel.readInt();
        this.Z2 = parcel.readInt();
        this.f169544a3 = parcel.readString();
        this.f169545b3 = parcel.readString();
        this.f169547d3 = parcel.readString();
        this.f169548e3 = parcel.readLong();
        this.f169549f3 = parcel.readString();
        this.f169550g3 = parcel.readString();
        this.f169551h3 = parcel.readString();
        this.f169552i3 = parcel.readString();
        this.f169553j3 = parcel.readString();
        this.f169554k3 = parcel.readString();
        this.f169555l3 = parcel.readString();
        this.f169556m3 = parcel.readString();
        parcel.readStringList(this.f169557n3);
        this.f169558o3 = parcel.readString();
        this.f169559p3 = parcel.readString();
        this.f169560q3 = parcel.readInt();
        this.f169561r3 = parcel.readString();
        parcel.readStringList(this.f169562s3);
    }
}
