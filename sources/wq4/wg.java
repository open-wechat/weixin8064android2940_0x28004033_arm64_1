package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class wg extends yf5 {
    public String A;
    public int B;
    public fi4 C;
    public int D;
    public String E;
    public int F;

    /* renamed from: d */
    public String f413337d;

    /* renamed from: e */
    public String f413338e;

    /* renamed from: f */
    public int f413339f;

    /* renamed from: g */
    public String f413340g;

    /* renamed from: h */
    public String f413341h;

    /* renamed from: i */
    public sn3 f413342i;

    /* renamed from: m */
    public pm f413343m;

    /* renamed from: n */
    public gi4 f413344n;

    /* renamed from: o */
    public String f413345o;

    /* renamed from: p */
    public int f413346p;

    /* renamed from: q */
    public String f413347q;

    /* renamed from: r */
    public int f413348r;

    /* renamed from: s */
    public sh5 f413349s;

    /* renamed from: t */
    public String f413350t;

    /* renamed from: u */
    public String f413351u;

    /* renamed from: v */
    public ft5 f413352v;

    /* renamed from: w */
    public int f413353w;

    /* renamed from: x */
    public String f413354x;

    /* renamed from: y */
    public String f413355y;

    /* renamed from: z */
    public int f413356z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wg)) {
            return false;
        }
        wg wgVar = (wg) fVar;
        return oy0.f.a(this.BaseResponse, wgVar.BaseResponse) && oy0.f.a(this.f413337d, wgVar.f413337d) && oy0.f.a(this.f413338e, wgVar.f413338e) && oy0.f.a(Integer.valueOf(this.f413339f), Integer.valueOf(wgVar.f413339f)) && oy0.f.a(this.f413340g, wgVar.f413340g) && oy0.f.a(this.f413341h, wgVar.f413341h) && oy0.f.a(this.f413342i, wgVar.f413342i) && oy0.f.a(this.f413343m, wgVar.f413343m) && oy0.f.a(this.f413344n, wgVar.f413344n) && oy0.f.a(this.f413345o, wgVar.f413345o) && oy0.f.a(Integer.valueOf(this.f413346p), Integer.valueOf(wgVar.f413346p)) && oy0.f.a(this.f413347q, wgVar.f413347q) && oy0.f.a(Integer.valueOf(this.f413348r), Integer.valueOf(wgVar.f413348r)) && oy0.f.a(this.f413349s, wgVar.f413349s) && oy0.f.a(this.f413350t, wgVar.f413350t) && oy0.f.a(this.f413351u, wgVar.f413351u) && oy0.f.a(this.f413352v, wgVar.f413352v) && oy0.f.a(Integer.valueOf(this.f413353w), Integer.valueOf(wgVar.f413353w)) && oy0.f.a(this.f413354x, wgVar.f413354x) && oy0.f.a(this.f413355y, wgVar.f413355y) && oy0.f.a(Integer.valueOf(this.f413356z), Integer.valueOf(wgVar.f413356z)) && oy0.f.a(this.A, wgVar.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(wgVar.B)) && oy0.f.a(this.C, wgVar.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(wgVar.D)) && oy0.f.a(this.E, wgVar.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(wgVar.F));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f413337d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413338e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f413339f);
            String str3 = this.f413340g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f413341h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            sn3 sn3Var = this.f413342i;
            if (sn3Var != null) {
                aVar.i(7, sn3Var.computeSize());
                this.f413342i.writeFields(aVar);
            }
            pm pmVar = this.f413343m;
            if (pmVar != null) {
                aVar.i(8, pmVar.computeSize());
                this.f413343m.writeFields(aVar);
            }
            gi4 gi4Var = this.f413344n;
            if (gi4Var != null) {
                aVar.i(9, gi4Var.computeSize());
                this.f413344n.writeFields(aVar);
            }
            String str5 = this.f413345o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            aVar.e(11, this.f413346p);
            String str6 = this.f413347q;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            aVar.e(13, this.f413348r);
            sh5 sh5Var = this.f413349s;
            if (sh5Var != null) {
                aVar.i(14, sh5Var.computeSize());
                this.f413349s.writeFields(aVar);
            }
            String str7 = this.f413350t;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            String str8 = this.f413351u;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            ft5 ft5Var = this.f413352v;
            if (ft5Var != null) {
                aVar.i(17, ft5Var.computeSize());
                this.f413352v.writeFields(aVar);
            }
            aVar.e(18, this.f413353w);
            String str9 = this.f413354x;
            if (str9 != null) {
                aVar.j(19, str9);
            }
            String str10 = this.f413355y;
            if (str10 != null) {
                aVar.j(20, str10);
            }
            aVar.e(21, this.f413356z);
            String str11 = this.A;
            if (str11 != null) {
                aVar.j(22, str11);
            }
            aVar.e(23, this.B);
            fi4 fi4Var = this.C;
            if (fi4Var != null) {
                aVar.i(24, fi4Var.computeSize());
                this.C.writeFields(aVar);
            }
            aVar.e(25, this.D);
            String str12 = this.E;
            if (str12 != null) {
                aVar.j(26, str12);
            }
            aVar.e(27, this.F);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str13 = this.f413337d;
            if (str13 != null) {
                i17 += gl5.a.j(2, str13);
            }
            String str14 = this.f413338e;
            if (str14 != null) {
                i17 += gl5.a.j(3, str14);
            }
            int iE = i17 + gl5.a.e(4, this.f413339f);
            String str15 = this.f413340g;
            if (str15 != null) {
                iE += gl5.a.j(5, str15);
            }
            String str16 = this.f413341h;
            if (str16 != null) {
                iE += gl5.a.j(6, str16);
            }
            sn3 sn3Var2 = this.f413342i;
            if (sn3Var2 != null) {
                iE += gl5.a.i(7, sn3Var2.computeSize());
            }
            pm pmVar2 = this.f413343m;
            if (pmVar2 != null) {
                iE += gl5.a.i(8, pmVar2.computeSize());
            }
            gi4 gi4Var2 = this.f413344n;
            if (gi4Var2 != null) {
                iE += gl5.a.i(9, gi4Var2.computeSize());
            }
            String str17 = this.f413345o;
            if (str17 != null) {
                iE += gl5.a.j(10, str17);
            }
            int iE2 = iE + gl5.a.e(11, this.f413346p);
            String str18 = this.f413347q;
            if (str18 != null) {
                iE2 += gl5.a.j(12, str18);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f413348r);
            sh5 sh5Var2 = this.f413349s;
            if (sh5Var2 != null) {
                iE3 += gl5.a.i(14, sh5Var2.computeSize());
            }
            String str19 = this.f413350t;
            if (str19 != null) {
                iE3 += gl5.a.j(15, str19);
            }
            String str20 = this.f413351u;
            if (str20 != null) {
                iE3 += gl5.a.j(16, str20);
            }
            ft5 ft5Var2 = this.f413352v;
            if (ft5Var2 != null) {
                iE3 += gl5.a.i(17, ft5Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(18, this.f413353w);
            String str21 = this.f413354x;
            if (str21 != null) {
                iE4 += gl5.a.j(19, str21);
            }
            String str22 = this.f413355y;
            if (str22 != null) {
                iE4 += gl5.a.j(20, str22);
            }
            int iE5 = iE4 + gl5.a.e(21, this.f413356z);
            String str23 = this.A;
            if (str23 != null) {
                iE5 += gl5.a.j(22, str23);
            }
            int iE6 = iE5 + gl5.a.e(23, this.B);
            fi4 fi4Var2 = this.C;
            if (fi4Var2 != null) {
                iE6 += gl5.a.i(24, fi4Var2.computeSize());
            }
            int iE7 = iE6 + gl5.a.e(25, this.D);
            String str24 = this.E;
            if (str24 != null) {
                iE7 += gl5.a.j(26, str24);
            }
            return iE7 + gl5.a.e(27, this.F);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        wg wgVar = (wg) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    wgVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                wgVar.f413337d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wgVar.f413338e = aVar3.k(iIntValue);
                return 0;
            case 4:
                wgVar.f413339f = aVar3.g(iIntValue);
                return 0;
            case 5:
                wgVar.f413340g = aVar3.k(iIntValue);
                return 0;
            case 6:
                wgVar.f413341h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    sn3 sn3Var3 = new sn3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sn3Var3.parseFrom(bArr2);
                    }
                    wgVar.f413342i = sn3Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    pm pmVar3 = new pm();
                    if (bArr3 != null && bArr3.length > 0) {
                        pmVar3.parseFrom(bArr3);
                    }
                    wgVar.f413343m = pmVar3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    gi4 gi4Var3 = new gi4();
                    if (bArr4 != null && bArr4.length > 0) {
                        gi4Var3.parseFrom(bArr4);
                    }
                    wgVar.f413344n = gi4Var3;
                }
                return 0;
            case 10:
                wgVar.f413345o = aVar3.k(iIntValue);
                return 0;
            case 11:
                wgVar.f413346p = aVar3.g(iIntValue);
                return 0;
            case 12:
                wgVar.f413347q = aVar3.k(iIntValue);
                return 0;
            case 13:
                wgVar.f413348r = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    sh5 sh5Var3 = new sh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        sh5Var3.parseFrom(bArr5);
                    }
                    wgVar.f413349s = sh5Var3;
                }
                return 0;
            case 15:
                wgVar.f413350t = aVar3.k(iIntValue);
                return 0;
            case 16:
                wgVar.f413351u = aVar3.k(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    ft5 ft5Var3 = new ft5();
                    if (bArr6 != null && bArr6.length > 0) {
                        ft5Var3.parseFrom(bArr6);
                    }
                    wgVar.f413352v = ft5Var3;
                }
                return 0;
            case 18:
                wgVar.f413353w = aVar3.g(iIntValue);
                return 0;
            case 19:
                wgVar.f413354x = aVar3.k(iIntValue);
                return 0;
            case 20:
                wgVar.f413355y = aVar3.k(iIntValue);
                return 0;
            case 21:
                wgVar.f413356z = aVar3.g(iIntValue);
                return 0;
            case 22:
                wgVar.A = aVar3.k(iIntValue);
                return 0;
            case 23:
                wgVar.B = aVar3.g(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    fi4 fi4Var3 = new fi4();
                    if (bArr7 != null && bArr7.length > 0) {
                        fi4Var3.parseFrom(bArr7);
                    }
                    wgVar.C = fi4Var3;
                }
                return 0;
            case 25:
                wgVar.D = aVar3.g(iIntValue);
                return 0;
            case 26:
                wgVar.E = aVar3.k(iIntValue);
                return 0;
            case 27:
                wgVar.F = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "ticket", this.f413337d, false);
            eVar.d(jSONObject, "SmsNo", this.f413338e, false);
            eVar.d(jSONObject, "NeedSetPwd", Integer.valueOf(this.f413339f), false);
            eVar.d(jSONObject, "Pwd", this.f413340g, false);
            eVar.d(jSONObject, "Username", this.f413341h, false);
            eVar.d(jSONObject, "NewHostList", this.f413342i, false);
            eVar.d(jSONObject, "BuiltinIPList", this.f413343m, false);
            eVar.d(jSONObject, "NetworkControl", this.f413344n, false);
            eVar.d(jSONObject, "AuthTicket", this.f413345o, false);
            eVar.d(jSONObject, "SafeDevice", Integer.valueOf(this.f413346p), false);
            eVar.d(jSONObject, "CC", this.f413347q, false);
            eVar.d(jSONObject, "ObsoleteItem1", Integer.valueOf(this.f413348r), false);
            eVar.d(jSONObject, "SafeDeviceList", this.f413349s, false);
            eVar.d(jSONObject, "PureMobile", this.f413350t, false);
            eVar.d(jSONObject, "FormatedMobile", this.f413351u, false);
            eVar.d(jSONObject, "ShowStyle", this.f413352v, false);
            eVar.d(jSONObject, "MmtlsControlBitFlag", Integer.valueOf(this.f413353w), false);
            eVar.d(jSONObject, "SmsUpCode", this.f413354x, false);
            eVar.d(jSONObject, "SmsUpMobile", this.f413355y, false);
            eVar.d(jSONObject, "MobileCheckType", Integer.valueOf(this.f413356z), false);
            eVar.d(jSONObject, "RegSessionId", this.A, false);
            eVar.d(jSONObject, "Restart", Integer.valueOf(this.B), false);
            eVar.d(jSONObject, "networkCheckExtInfo", this.C, false);
            eVar.d(jSONObject, "CertRegion", Integer.valueOf(this.D), false);
            eVar.d(jSONObject, "VerifyTicket", this.E, false);
            eVar.d(jSONObject, "NeedDoPostCheck", Integer.valueOf(this.F), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
