package com.tencent.mm.plugin.card.sharecard.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cm1.j;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.y9;
import gm1.t0;
import ht4.e0;
import nm1.f;
import om1.h;
import um1.a0;
import wq4.ds;
import wq4.rr;
import wq4.rr5;
import wq4.vr;
import wq4.zq;

/* loaded from: classes13.dex */
public class ShareCardInfo extends y9 implements Parcelable, j {
    public ds Y;
    public zq Z;

    /* renamed from: p0, reason: collision with root package name */
    public rr5 f89312p0;

    /* renamed from: x0, reason: collision with root package name */
    public vr f89313x0;

    /* renamed from: y0, reason: collision with root package name */
    public String f89314y0 = "";

    /* renamed from: l1, reason: collision with root package name */
    public static final e0 f89311l1 = y9.initAutoDBInfo(ShareCardInfo.class);
    public static final Parcelable.Creator<ShareCardInfo> CREATOR = new h();

    public ShareCardInfo() {
    }

    @Override // cm1.j
    public String A(int i16) {
        return i16 == 10 ? (String) t0.ga().a("key_share_card_local_city") : (i16 == 0 && f.c()) ? a3.f181964e.getString(R.string.aut) : "";
    }

    @Override // cm1.j
    public boolean C() {
        zq zqVar = this.Z;
        return zqVar != null && zqVar.f416314d == 0;
    }

    @Override // cm1.j
    public String D() {
        return this.f89314y0;
    }

    @Override // cm1.j
    public int G() {
        return this.field_categoryType;
    }

    @Override // cm1.j
    public vr H() {
        vr vrVar = this.f89313x0;
        if (vrVar != null) {
            return vrVar;
        }
        try {
            vr vrVar2 = (vr) new vr().parseFrom(this.field_shopInfoData);
            this.f89313x0 = vrVar2;
            return vrVar2;
        } catch (Exception e16) {
            m2.e("MicroMsg.ShareCardInfo", "getShopInfo fail ex = %s", e16.getMessage());
            m2.n("MicroMsg.ShareCardInfo", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // cm1.j
    public boolean K() {
        return (x0().E & 8) > 0;
    }

    @Override // cm1.j
    public boolean O() {
        return x0() != null && x0().f397566i == 11;
    }

    @Override // cm1.j
    public long R() {
        return this.field_local_updateTime;
    }

    @Override // cm1.j
    public boolean W() {
        return x0() != null && x0().f397566i == 20;
    }

    @Override // cm1.j
    public rr5 Z() {
        rr5 rr5Var = this.f89312p0;
        if (rr5Var != null) {
            return rr5Var;
        }
        try {
            rr5 rr5Var2 = (rr5) new rr5().parseFrom(this.field_shareInfoData);
            this.f89312p0 = rr5Var2;
            return rr5Var2;
        } catch (Exception e16) {
            m2.e("MicroMsg.ShareCardInfo", "getShareInfo fail, ex = %s", e16.getMessage());
            m2.n("MicroMsg.ShareCardInfo", e16, "", new Object[0]);
            return new rr5();
        }
    }

    @Override // cm1.j
    public String a() {
        return this.field_from_username;
    }

    @Override // cm1.j
    public boolean a0() {
        if (!C()) {
            return false;
        }
        if (this.Y != null) {
            m2.j("MicroMsg.ShareCardInfo", "is_acceptable:" + this.Y.S, null);
        }
        m2.j("MicroMsg.ShareCardInfo", "stock_num:" + this.Z.f416325r + " limit_num:" + this.Z.f416326s, null);
        ds dsVar = this.Y;
        if (dsVar != null && dsVar.S == 1) {
            return true;
        }
        if (dsVar != null && dsVar.S == 0) {
            return false;
        }
        zq zqVar = this.Z;
        if (zqVar.f416325r != 0) {
            int i16 = zqVar.f416326s;
        }
        return false;
    }

    @Override // cm1.j
    public boolean b() {
        return (x0().E & 16) == 0;
    }

    @Override // cm1.j
    public boolean c() {
        return a0.B(x0().f397566i);
    }

    @Override // cm1.j
    public boolean d() {
        return x0() != null && x0().f397566i == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // cm1.j
    public boolean e() {
        return x0() != null && x0().R == 1;
    }

    @Override // cm1.j
    public String f() {
        return this.field_card_tp_id;
    }

    @Override // cm1.j
    public void f0(vr vrVar) {
        this.f89313x0 = vrVar;
        try {
            this.field_shopInfoData = vrVar.toByteArray();
        } catch (Exception e16) {
            m2.e("MicroMsg.ShareCardInfo", "setShopInfo fail, ex = %s", e16.getMessage());
            m2.n("MicroMsg.ShareCardInfo", e16, "", new Object[0]);
        }
    }

    @Override // cm1.j
    public String g() {
        return this.field_card_id;
    }

    @Override // gl.y9, ht4.f0
    public e0 getDBInfo() {
        return f89311l1;
    }

    @Override // cm1.j
    public boolean h() {
        return false;
    }

    @Override // cm1.j
    public boolean i() {
        return x0() != null && x0().L == 1;
    }

    @Override // cm1.j
    public boolean l() {
        return (x0().E & 1) == 0;
    }

    @Override // cm1.j
    public boolean l0() {
        return (x0().E & 2) > 0;
    }

    @Override // cm1.j
    public boolean m() {
        rr rrVar;
        ds dsVar = this.Y;
        if (dsVar == null || (rrVar = dsVar.I) == null || TextUtils.isEmpty(rrVar.f409230e)) {
            return false;
        }
        rr rrVar2 = this.Y.I;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i16 = rrVar2.f409232g;
        return i16 > 0 && i16 - iCurrentTimeMillis > 0;
    }

    @Override // cm1.j
    public boolean o() {
        return x0() != null && x0().f397566i == 10;
    }

    @Override // cm1.j
    public boolean p() {
        return (x0().B & 1) == 0;
    }

    @Override // cm1.j
    public zq q0() {
        zq zqVar = this.Z;
        if (zqVar != null) {
            return zqVar;
        }
        try {
            zq zqVar2 = (zq) new zq().parseFrom(this.field_dataInfoData);
            this.Z = zqVar2;
            return zqVar2;
        } catch (Exception e16) {
            m2.e("MicroMsg.ShareCardInfo", "getDataInfo fail, ex = %s", e16.getMessage());
            m2.n("MicroMsg.ShareCardInfo", e16, "", new Object[0]);
            return new zq();
        }
    }

    @Override // cm1.j
    public void s0(zq zqVar) {
        this.Z = zqVar;
        if (zqVar != null) {
            try {
                this.field_dataInfoData = zqVar.toByteArray();
            } catch (Exception e16) {
                m2.e("MicroMsg.ShareCardInfo", "setDataInfo fail, ex = %s", e16.getMessage());
                m2.n("MicroMsg.ShareCardInfo", e16, "", new Object[0]);
            }
        }
    }

    @Override // cm1.j
    public boolean t() {
        return (x0().B & 2) == 0;
    }

    @Override // cm1.j
    public void t0(String str) {
        this.field_from_username = str;
    }

    @Override // cm1.j
    public String v(int i16) {
        return "";
    }

    @Override // cm1.j
    public boolean v0() {
        return x0() != null && x0().f397566i == 30;
    }

    @Override // cm1.j
    public boolean w() {
        if (!C()) {
            return false;
        }
        if (this.Y != null) {
            m2.j("MicroMsg.ShareCardInfo", "is_acceptable:" + this.Y.S, null);
        }
        m2.j("MicroMsg.ShareCardInfo", "avail_num:" + this.Z.f416321n, null);
        ds dsVar = this.Y;
        if ((dsVar != null && dsVar.S == 1) || this.Z.f416321n > 0) {
            return true;
        }
        if (dsVar != null) {
            int i16 = dsVar.S;
        }
        return false;
    }

    @Override // cm1.j
    public boolean w0() {
        return (x0().E & 4) > 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.field_card_id);
        parcel.writeString(this.field_card_tp_id);
        parcel.writeString(this.field_from_username);
        parcel.writeInt(this.field_status);
        parcel.writeLong(this.field_share_time);
        parcel.writeLong(this.field_local_updateTime);
        parcel.writeLong(this.field_updateTime);
        parcel.writeLong(this.field_updateSeq);
        parcel.writeLong(this.field_block_mask);
        parcel.writeLong(this.field_end_time);
        parcel.writeInt(this.field_categoryType);
        parcel.writeInt(this.field_itemIndex);
        byte[] bArr = this.field_dataInfoData;
        int i17 = 0;
        if (bArr != null) {
            parcel.writeInt(bArr.length);
            int i18 = 0;
            while (true) {
                byte[] bArr2 = this.field_dataInfoData;
                if (i18 >= bArr2.length) {
                    break;
                }
                parcel.writeByte(bArr2[i18]);
                i18++;
            }
        }
        byte[] bArr3 = this.field_cardTpInfoData;
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            int i19 = 0;
            while (true) {
                byte[] bArr4 = this.field_cardTpInfoData;
                if (i19 >= bArr4.length) {
                    break;
                }
                parcel.writeByte(bArr4[i19]);
                i19++;
            }
        }
        byte[] bArr5 = this.field_shareInfoData;
        if (bArr5 != null) {
            parcel.writeInt(bArr5.length);
            int i26 = 0;
            while (true) {
                byte[] bArr6 = this.field_shareInfoData;
                if (i26 >= bArr6.length) {
                    break;
                }
                parcel.writeByte(bArr6[i26]);
                i26++;
            }
        }
        byte[] bArr7 = this.field_shopInfoData;
        if (bArr7 == null) {
            return;
        }
        parcel.writeInt(bArr7.length);
        while (true) {
            byte[] bArr8 = this.field_shopInfoData;
            if (i17 >= bArr8.length) {
                return;
            }
            parcel.writeByte(bArr8[i17]);
            i17++;
        }
    }

    @Override // cm1.j
    public ds x0() {
        ds dsVar = this.Y;
        if (dsVar != null) {
            return dsVar;
        }
        try {
            ds dsVar2 = (ds) new ds().parseFrom(this.field_cardTpInfoData);
            this.Y = dsVar2;
            return dsVar2;
        } catch (Exception e16) {
            m2.e("MicroMsg.ShareCardInfo", "getCardTpInfo fail, ex = %s", e16.getMessage());
            m2.n("MicroMsg.ShareCardInfo", e16, "", new Object[0]);
            return new ds();
        }
    }

    @Override // cm1.j
    public boolean y() {
        ds dsVar = this.Y;
        return dsVar != null && dsVar.W == 1;
    }

    @Override // cm1.j
    public boolean z() {
        return x0() != null && x0().L == 0;
    }

    public ShareCardInfo(Parcel parcel) {
        this.field_card_id = parcel.readString();
        this.field_card_tp_id = parcel.readString();
        this.field_from_username = parcel.readString();
        this.field_status = parcel.readInt();
        this.field_share_time = parcel.readLong();
        this.field_local_updateTime = parcel.readLong();
        this.field_updateTime = parcel.readLong();
        this.field_updateSeq = parcel.readLong();
        this.field_block_mask = parcel.readLong();
        this.field_end_time = parcel.readLong();
        this.field_categoryType = parcel.readInt();
        this.field_itemIndex = parcel.readInt();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            this.field_dataInfoData = new byte[i16];
            for (int i17 = 0; i17 < i16; i17++) {
                this.field_dataInfoData[i17] = parcel.readByte();
            }
        }
        int i18 = parcel.readInt();
        if (i18 > 0) {
            this.field_cardTpInfoData = new byte[i18];
            for (int i19 = 0; i19 < i18; i19++) {
                this.field_cardTpInfoData[i19] = parcel.readByte();
            }
        }
        int i26 = parcel.readInt();
        if (i26 > 0) {
            this.field_shareInfoData = new byte[i26];
            for (int i27 = 0; i27 < i26; i27++) {
                this.field_shareInfoData[i27] = parcel.readByte();
            }
        }
        int i28 = parcel.readInt();
        if (i28 > 0) {
            this.field_shopInfoData = new byte[i28];
            for (int i29 = 0; i29 < i28; i29++) {
                this.field_shopInfoData[i29] = parcel.readByte();
            }
        }
    }
}
