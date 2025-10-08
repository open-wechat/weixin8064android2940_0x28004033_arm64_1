package com.tencent.mm.storage;

import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes7.dex */
public class g implements yu4.a {
    private String field_alias;
    public String field_conRemark;
    public int field_deleteFlag;
    public String field_descWording;
    public String field_descWordingId;
    public String field_descWordingQuanpin;
    public byte[] field_lvbuff;
    private String field_nickname;
    public String field_openImAppid;
    public String field_remarkDesc;
    public int field_showHead;
    public String field_signature;
    private String field_username;
    private int field_verifyFlag;
    public int field_weiboFlag;

    @Override // yu4.a
    public void E(int i16, byte[] bArr) {
        if (i16 == 9) {
            this.field_lvbuff = bArr;
        }
    }

    @Override // yu4.a
    public void J(int i16, long j16) {
        if (i16 == 4) {
            this.field_verifyFlag = (int) j16;
            return;
        }
        if (i16 == 5) {
            this.field_showHead = (int) j16;
        } else if (i16 == 6) {
            this.field_weiboFlag = (int) j16;
        } else {
            if (i16 != 8) {
                return;
            }
            this.field_deleteFlag = (int) j16;
        }
    }

    @Override // yu4.a
    public void N(int i16, String str) {
        if (i16 == 0) {
            this.field_username = str;
        }
        if (i16 == 1) {
            this.field_nickname = str;
            return;
        }
        if (i16 == 2) {
            this.field_alias = str;
            return;
        }
        if (i16 == 3) {
            this.field_conRemark = str;
            return;
        }
        switch (i16) {
            case 10:
                this.field_descWordingId = str;
                break;
            case 11:
                this.field_openImAppid = str;
                break;
            case 12:
                this.field_descWording = str;
                break;
            case 13:
                this.field_descWordingQuanpin = str;
                break;
        }
    }

    public void a(Cursor cursor) {
        this.field_username = cursor.getString(0);
        this.field_nickname = cursor.getString(1);
        this.field_alias = cursor.getString(2);
        this.field_conRemark = cursor.getString(3);
        this.field_verifyFlag = cursor.getInt(4);
        this.field_showHead = cursor.getInt(5);
        this.field_weiboFlag = cursor.getInt(6);
        cursor.getLong(7);
        this.field_deleteFlag = cursor.getInt(8);
        this.field_lvbuff = cursor.getBlob(9);
        this.field_descWordingId = cursor.getString(10);
        this.field_openImAppid = cursor.getString(11);
        if (cursor.getColumnCount() >= 14) {
            this.field_descWording = cursor.getString(12);
            this.field_descWordingQuanpin = cursor.getString(13);
        }
        f();
    }

    public void b(d3 d3Var) {
        this.field_username = d3Var.h1();
        this.field_nickname = d3Var.S0();
        this.field_alias = d3Var.y0();
        this.field_conRemark = d3Var.F0();
        this.field_verifyFlag = d3Var.l1();
        this.field_showHead = d3Var.c1();
        this.field_weiboFlag = d3Var.p1();
        this.field_deleteFlag = d3Var.L0();
        this.field_lvbuff = d3Var.R0();
        if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(this.field_username)) {
            this.field_descWording = ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).Fa(this.field_username, false);
            this.field_openImAppid = ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).Ba(this.field_username);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ya(this.field_username)) && !com.tencent.mm.sdk.platformtools.x8.K0(this.field_openImAppid)) {
                bw.g1 g1Var = (bw.g1) bv4.n0.c(bw.g1.class);
                String str = this.field_username;
                bw.j jVar = (bw.j) g1Var;
                String strBa = jVar.Ba(str);
                String strYa = jVar.ya(str);
                String str2 = "";
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strBa) && !com.tencent.mm.sdk.platformtools.x8.K0(strYa)) {
                    ox0.i2 i2Var = (ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class));
                    i2Var.getClass();
                    wx0.k kVar = new wx0.k();
                    kVar.field_appid = strBa;
                    kVar.field_language = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    kVar.field_wordingId = strYa;
                    ((lx0.l) bv4.n0.c(lx0.l.class)).ya().get(kVar, "appid", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "wordingId");
                    if (kVar.systemRowid == -1) {
                        i2Var.aa(strBa, com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a), strYa, 0);
                    } else {
                        str2 = kVar.field_quanpin;
                    }
                    kotlin.jvm.internal.o.f(str2, "getWordingQuanPinFromID(...)");
                }
                this.field_descWordingQuanpin = str2;
            }
        } else {
            this.field_descWording = d3Var.O0();
            this.field_openImAppid = d3Var.V0();
        }
        f();
    }

    public String c() {
        String str = this.field_conRemark;
        if (str != null && !str.trim().equals("")) {
            return this.field_conRemark;
        }
        String str2 = this.field_username;
        com.tencent.mm.contact.j jVar = com.tencent.mm.contact.l.B2;
        String strReplace = null;
        String strA = jVar != null ? ((com.tencent.mm.app.j7) jVar).a(str2) : null;
        if (strA != null) {
            return strA;
        }
        String str3 = this.field_nickname;
        if (str3 != null && str3.length() > 0) {
            return this.field_nickname;
        }
        String str4 = this.field_alias;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            return str4;
        }
        String str5 = this.field_username;
        if (str5 != null) {
            if (str5.toLowerCase().endsWith("@t.qq.com")) {
                strReplace = "@" + str5.replace("@t.qq.com", "");
            } else if (str5.toLowerCase().endsWith("@qqim")) {
                strReplace = str5.replace("@qqim", "");
                long jLongValue = Long.valueOf(strReplace).longValue();
                if (jLongValue < 0) {
                    strReplace = new rj.v(jLongValue).toString();
                }
            } else {
                strReplace = str5;
            }
        }
        return (strReplace == null || strReplace.length() == 0) ? this.field_username : strReplace;
    }

    public String d() {
        return this.field_nickname;
    }

    public String e() {
        return this.field_username;
    }

    public void f() {
        byte[] bArr = this.field_lvbuff;
        if (bArr == null || bArr == null) {
            return;
        }
        try {
            if (bArr.length == 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
            if (e2Var.i(bArr) != 0) {
                return;
            }
            e2Var.n(4);
            e2Var.n(4);
            e2Var.o();
            e2Var.n(8);
            e2Var.n(4);
            e2Var.o();
            e2Var.o();
            e2Var.n(4);
            e2Var.n(4);
            e2Var.o();
            e2Var.o();
            e2Var.n(4);
            e2Var.n(4);
            this.field_signature = e2Var.g();
            e2Var.o();
            e2Var.o();
            e2Var.o();
            e2Var.n(4);
            e2Var.n(4);
            e2Var.o();
            e2Var.n(4);
            e2Var.o();
            e2Var.o();
            e2Var.n(4);
            e2Var.n(4);
            if (!e2Var.c()) {
                this.field_remarkDesc = e2Var.g();
            }
            this.field_lvbuff = null;
        } catch (Exception e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressUIContact", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
    }

    @Override // yu4.a
    public Object getKey() {
        return this.field_username;
    }

    @Override // yu4.a
    public void r(int i16, double d16) {
    }

    @Override // yu4.a
    public void s(int i16) {
    }

    @Override // yu4.a
    public void u() {
        f();
    }
}
