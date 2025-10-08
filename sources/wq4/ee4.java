package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ee4 extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public int C;
    public String D;
    public int E;
    public bk3 F;
    public String G;
    public String H;
    public int I;

    /* renamed from: J */
    public int f398122J;
    public long K;
    public String L;
    public int M;
    public int N;
    public String P;
    public int Q;
    public String R;
    public String S;

    /* renamed from: d */
    public int f398123d;

    /* renamed from: e */
    public oh5 f398124e;

    /* renamed from: f */
    public oh5 f398125f;

    /* renamed from: g */
    public int f398126g;

    /* renamed from: h */
    public oh5 f398127h;

    /* renamed from: i */
    public oh5 f398128i;

    /* renamed from: m */
    public int f398129m;

    /* renamed from: n */
    public int f398130n;

    /* renamed from: o */
    public com.tencent.mm.protobuf.g f398131o;

    /* renamed from: p */
    public int f398132p;

    /* renamed from: q */
    public String f398133q;

    /* renamed from: r */
    public String f398134r;

    /* renamed from: s */
    public String f398135s;

    /* renamed from: t */
    public int f398136t;

    /* renamed from: u */
    public kb0 f398137u;

    /* renamed from: v */
    public int f398138v;

    /* renamed from: w */
    public int f398139w;

    /* renamed from: x */
    public String f398140x;

    /* renamed from: y */
    public int f398141y;

    /* renamed from: z */
    public int f398142z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ee4)) {
            return false;
        }
        ee4 ee4Var = (ee4) fVar;
        return oy0.f.a(Integer.valueOf(this.f398123d), Integer.valueOf(ee4Var.f398123d)) && oy0.f.a(this.f398124e, ee4Var.f398124e) && oy0.f.a(this.f398125f, ee4Var.f398125f) && oy0.f.a(Integer.valueOf(this.f398126g), Integer.valueOf(ee4Var.f398126g)) && oy0.f.a(this.f398127h, ee4Var.f398127h) && oy0.f.a(this.f398128i, ee4Var.f398128i) && oy0.f.a(Integer.valueOf(this.f398129m), Integer.valueOf(ee4Var.f398129m)) && oy0.f.a(Integer.valueOf(this.f398130n), Integer.valueOf(ee4Var.f398130n)) && oy0.f.a(this.f398131o, ee4Var.f398131o) && oy0.f.a(Integer.valueOf(this.f398132p), Integer.valueOf(ee4Var.f398132p)) && oy0.f.a(this.f398133q, ee4Var.f398133q) && oy0.f.a(this.f398134r, ee4Var.f398134r) && oy0.f.a(this.f398135s, ee4Var.f398135s) && oy0.f.a(Integer.valueOf(this.f398136t), Integer.valueOf(ee4Var.f398136t)) && oy0.f.a(this.f398137u, ee4Var.f398137u) && oy0.f.a(Integer.valueOf(this.f398138v), Integer.valueOf(ee4Var.f398138v)) && oy0.f.a(Integer.valueOf(this.f398139w), Integer.valueOf(ee4Var.f398139w)) && oy0.f.a(this.f398140x, ee4Var.f398140x) && oy0.f.a(Integer.valueOf(this.f398141y), Integer.valueOf(ee4Var.f398141y)) && oy0.f.a(Integer.valueOf(this.f398142z), Integer.valueOf(ee4Var.f398142z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(ee4Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(ee4Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(ee4Var.C)) && oy0.f.a(this.D, ee4Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(ee4Var.E)) && oy0.f.a(this.F, ee4Var.F) && oy0.f.a(this.G, ee4Var.G) && oy0.f.a(this.H, ee4Var.H) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(ee4Var.I)) && oy0.f.a(Integer.valueOf(this.f398122J), Integer.valueOf(ee4Var.f398122J)) && oy0.f.a(Long.valueOf(this.K), Long.valueOf(ee4Var.K)) && oy0.f.a(this.L, ee4Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(ee4Var.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(ee4Var.N)) && oy0.f.a(this.P, ee4Var.P) && oy0.f.a(Integer.valueOf(this.Q), Integer.valueOf(ee4Var.Q)) && oy0.f.a(this.R, ee4Var.R) && oy0.f.a(this.S, ee4Var.S);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398123d);
            oh5 oh5Var = this.f398124e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f398124e.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f398125f;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f398125f.writeFields(aVar);
            }
            aVar.e(4, this.f398126g);
            oh5 oh5Var3 = this.f398127h;
            if (oh5Var3 != null) {
                aVar.i(5, oh5Var3.computeSize());
                this.f398127h.writeFields(aVar);
            }
            oh5 oh5Var4 = this.f398128i;
            if (oh5Var4 != null) {
                aVar.i(6, oh5Var4.computeSize());
                this.f398128i.writeFields(aVar);
            }
            aVar.e(7, this.f398129m);
            aVar.e(8, this.f398130n);
            com.tencent.mm.protobuf.g gVar = this.f398131o;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            aVar.e(10, this.f398132p);
            String str = this.f398133q;
            if (str != null) {
                aVar.j(11, str);
            }
            String str2 = this.f398134r;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            String str3 = this.f398135s;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            aVar.e(14, this.f398136t);
            kb0 kb0Var = this.f398137u;
            if (kb0Var != null) {
                aVar.i(15, kb0Var.computeSize());
                this.f398137u.writeFields(aVar);
            }
            aVar.e(16, this.f398138v);
            aVar.e(17, this.f398139w);
            String str4 = this.f398140x;
            if (str4 != null) {
                aVar.j(18, str4);
            }
            aVar.e(19, this.f398141y);
            aVar.e(20, this.f398142z);
            aVar.e(21, this.A);
            aVar.e(22, this.B);
            aVar.e(23, this.C);
            String str5 = this.D;
            if (str5 != null) {
                aVar.j(24, str5);
            }
            aVar.e(25, this.E);
            bk3 bk3Var = this.F;
            if (bk3Var != null) {
                aVar.i(26, bk3Var.computeSize());
                this.F.writeFields(aVar);
            }
            String str6 = this.G;
            if (str6 != null) {
                aVar.j(27, str6);
            }
            String str7 = this.H;
            if (str7 != null) {
                aVar.j(28, str7);
            }
            aVar.e(29, this.I);
            aVar.e(30, this.f398122J);
            aVar.h(31, this.K);
            String str8 = this.L;
            if (str8 != null) {
                aVar.j(32, str8);
            }
            aVar.e(33, this.M);
            aVar.e(34, this.N);
            String str9 = this.P;
            if (str9 != null) {
                aVar.j(35, str9);
            }
            aVar.e(36, this.Q);
            String str10 = this.R;
            if (str10 != null) {
                aVar.j(37, str10);
            }
            String str11 = this.S;
            if (str11 != null) {
                aVar.j(38, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398123d) + 0;
            oh5 oh5Var5 = this.f398124e;
            if (oh5Var5 != null) {
                iE += gl5.a.i(2, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f398125f;
            if (oh5Var6 != null) {
                iE += gl5.a.i(3, oh5Var6.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f398126g);
            oh5 oh5Var7 = this.f398127h;
            if (oh5Var7 != null) {
                iE2 += gl5.a.i(5, oh5Var7.computeSize());
            }
            oh5 oh5Var8 = this.f398128i;
            if (oh5Var8 != null) {
                iE2 += gl5.a.i(6, oh5Var8.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(7, this.f398129m) + gl5.a.e(8, this.f398130n);
            com.tencent.mm.protobuf.g gVar2 = this.f398131o;
            if (gVar2 != null) {
                iE3 += gl5.a.b(9, gVar2);
            }
            int iE4 = iE3 + gl5.a.e(10, this.f398132p);
            String str12 = this.f398133q;
            if (str12 != null) {
                iE4 += gl5.a.j(11, str12);
            }
            String str13 = this.f398134r;
            if (str13 != null) {
                iE4 += gl5.a.j(12, str13);
            }
            String str14 = this.f398135s;
            if (str14 != null) {
                iE4 += gl5.a.j(13, str14);
            }
            int iE5 = iE4 + gl5.a.e(14, this.f398136t);
            kb0 kb0Var2 = this.f398137u;
            if (kb0Var2 != null) {
                iE5 += gl5.a.i(15, kb0Var2.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(16, this.f398138v) + gl5.a.e(17, this.f398139w);
            String str15 = this.f398140x;
            if (str15 != null) {
                iE6 += gl5.a.j(18, str15);
            }
            int iE7 = iE6 + gl5.a.e(19, this.f398141y) + gl5.a.e(20, this.f398142z) + gl5.a.e(21, this.A) + gl5.a.e(22, this.B) + gl5.a.e(23, this.C);
            String str16 = this.D;
            if (str16 != null) {
                iE7 += gl5.a.j(24, str16);
            }
            int iE8 = iE7 + gl5.a.e(25, this.E);
            bk3 bk3Var2 = this.F;
            if (bk3Var2 != null) {
                iE8 += gl5.a.i(26, bk3Var2.computeSize());
            }
            String str17 = this.G;
            if (str17 != null) {
                iE8 += gl5.a.j(27, str17);
            }
            String str18 = this.H;
            if (str18 != null) {
                iE8 += gl5.a.j(28, str18);
            }
            int iE9 = iE8 + gl5.a.e(29, this.I) + gl5.a.e(30, this.f398122J) + gl5.a.h(31, this.K);
            String str19 = this.L;
            if (str19 != null) {
                iE9 += gl5.a.j(32, str19);
            }
            int iE10 = iE9 + gl5.a.e(33, this.M) + gl5.a.e(34, this.N);
            String str20 = this.P;
            if (str20 != null) {
                iE10 += gl5.a.j(35, str20);
            }
            int iE11 = iE10 + gl5.a.e(36, this.Q);
            String str21 = this.R;
            if (str21 != null) {
                iE11 += gl5.a.j(37, str21);
            }
            String str22 = this.S;
            return str22 != null ? iE11 + gl5.a.j(38, str22) : iE11;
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
        ee4 ee4Var = (ee4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ee4Var.f398123d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var9 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var9.b(bArr);
                    }
                    ee4Var.f398124e = oh5Var9;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    oh5 oh5Var10 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var10.b(bArr2);
                    }
                    ee4Var.f398125f = oh5Var10;
                }
                return 0;
            case 4:
                ee4Var.f398126g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    oh5 oh5Var11 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var11.b(bArr3);
                    }
                    ee4Var.f398127h = oh5Var11;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    oh5 oh5Var12 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var12.b(bArr4);
                    }
                    ee4Var.f398128i = oh5Var12;
                }
                return 0;
            case 7:
                ee4Var.f398129m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ee4Var.f398130n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ee4Var.f398131o = aVar3.d(iIntValue);
                return 0;
            case 10:
                ee4Var.f398132p = aVar3.g(iIntValue);
                return 0;
            case 11:
                ee4Var.f398133q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ee4Var.f398134r = aVar3.k(iIntValue);
                return 0;
            case 13:
                ee4Var.f398135s = aVar3.k(iIntValue);
                return 0;
            case 14:
                ee4Var.f398136t = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    kb0 kb0Var3 = new kb0();
                    if (bArr5 != null && bArr5.length > 0) {
                        kb0Var3.parseFrom(bArr5);
                    }
                    ee4Var.f398137u = kb0Var3;
                }
                return 0;
            case 16:
                ee4Var.f398138v = aVar3.g(iIntValue);
                return 0;
            case 17:
                ee4Var.f398139w = aVar3.g(iIntValue);
                return 0;
            case 18:
                ee4Var.f398140x = aVar3.k(iIntValue);
                return 0;
            case 19:
                ee4Var.f398141y = aVar3.g(iIntValue);
                return 0;
            case 20:
                ee4Var.f398142z = aVar3.g(iIntValue);
                return 0;
            case 21:
                ee4Var.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                ee4Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                ee4Var.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                ee4Var.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                ee4Var.E = aVar3.g(iIntValue);
                return 0;
            case 26:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    bk3 bk3Var3 = new bk3();
                    if (bArr6 != null && bArr6.length > 0) {
                        bk3Var3.parseFrom(bArr6);
                    }
                    ee4Var.F = bk3Var3;
                }
                return 0;
            case 27:
                ee4Var.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                ee4Var.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                ee4Var.I = aVar3.g(iIntValue);
                return 0;
            case 30:
                ee4Var.f398122J = aVar3.g(iIntValue);
                return 0;
            case 31:
                ee4Var.K = aVar3.i(iIntValue);
                return 0;
            case 32:
                ee4Var.L = aVar3.k(iIntValue);
                return 0;
            case 33:
                ee4Var.M = aVar3.g(iIntValue);
                return 0;
            case 34:
                ee4Var.N = aVar3.g(iIntValue);
                return 0;
            case 35:
                ee4Var.P = aVar3.k(iIntValue);
                return 0;
            case 36:
                ee4Var.Q = aVar3.g(iIntValue);
                return 0;
            case 37:
                ee4Var.R = aVar3.k(iIntValue);
                return 0;
            case 38:
                ee4Var.S = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f398123d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BitFlag", numValueOf, false);
            eVar.d(jSONObject, "UserName", this.f398124e, false);
            eVar.d(jSONObject, "NickName", this.f398125f, false);
            eVar.d(jSONObject, "BindUin", Integer.valueOf(this.f398126g), false);
            eVar.d(jSONObject, "BindEmail", this.f398127h, false);
            eVar.d(jSONObject, "BindMobile", this.f398128i, false);
            eVar.d(jSONObject, "Status", Integer.valueOf(this.f398129m), false);
            eVar.d(jSONObject, "ImgLen", Integer.valueOf(this.f398130n), false);
            eVar.d(jSONObject, "ImgBuf", this.f398131o, false);
            eVar.d(jSONObject, "Sex", Integer.valueOf(this.f398132p), false);
            eVar.d(jSONObject, "Province", this.f398133q, false);
            eVar.d(jSONObject, "City", this.f398134r, false);
            eVar.d(jSONObject, "Signature", this.f398135s, false);
            eVar.d(jSONObject, "PersonalCard", Integer.valueOf(this.f398136t), false);
            eVar.d(jSONObject, "DisturbSetting", this.f398137u, false);
            eVar.d(jSONObject, "PluginFlag", Integer.valueOf(this.f398138v), false);
            eVar.d(jSONObject, "VerifyFlag", Integer.valueOf(this.f398139w), false);
            eVar.d(jSONObject, "VerifyInfo", this.f398140x, false);
            eVar.d(jSONObject, "Point", Integer.valueOf(this.f398141y), false);
            eVar.d(jSONObject, "Experience", Integer.valueOf(this.f398142z), false);
            eVar.d(jSONObject, "Level", Integer.valueOf(this.A), false);
            eVar.d(jSONObject, "LevelLowExp", Integer.valueOf(this.B), false);
            eVar.d(jSONObject, "LevelHighExp", Integer.valueOf(this.C), false);
            eVar.d(jSONObject, "Weibo", this.D, false);
            eVar.d(jSONObject, "PluginSwitch", Integer.valueOf(this.E), false);
            eVar.d(jSONObject, "GmailList", this.F, false);
            eVar.d(jSONObject, "Alias", this.G, false);
            eVar.d(jSONObject, "WeiboNickname", this.H, false);
            eVar.d(jSONObject, "WeiboFlag", Integer.valueOf(this.I), false);
            eVar.d(jSONObject, "FaceBookFlag", Integer.valueOf(this.f398122J), false);
            eVar.d(jSONObject, "FBUserID", Long.valueOf(this.K), false);
            eVar.d(jSONObject, "FBUserName", this.L, false);
            eVar.d(jSONObject, "AlbumStyle", Integer.valueOf(this.M), false);
            eVar.d(jSONObject, "AlbumFlag", Integer.valueOf(this.N), false);
            eVar.d(jSONObject, "AlbumBGImgID", this.P, false);
            eVar.d(jSONObject, "TXNewsCategory", Integer.valueOf(this.Q), false);
            eVar.d(jSONObject, "FBToken", this.R, false);
            eVar.d(jSONObject, "Country", this.S, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
