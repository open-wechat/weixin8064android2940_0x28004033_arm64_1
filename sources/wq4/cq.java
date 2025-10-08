package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class cq extends df5 {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f396641J;
    public String K;
    public gp3 L;
    public hp3 M;
    public String N;

    /* renamed from: d, reason: collision with root package name */
    public String f396642d;

    /* renamed from: e, reason: collision with root package name */
    public String f396643e;

    /* renamed from: f, reason: collision with root package name */
    public String f396644f;

    /* renamed from: g, reason: collision with root package name */
    public int f396645g;

    /* renamed from: h, reason: collision with root package name */
    public int f396646h;

    /* renamed from: i, reason: collision with root package name */
    public String f396647i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f396648m;

    /* renamed from: n, reason: collision with root package name */
    public int f396649n;

    /* renamed from: o, reason: collision with root package name */
    public float f396650o;

    /* renamed from: p, reason: collision with root package name */
    public float f396651p;

    /* renamed from: q, reason: collision with root package name */
    public String f396652q;

    /* renamed from: r, reason: collision with root package name */
    public int f396653r;

    /* renamed from: s, reason: collision with root package name */
    public int f396654s;

    /* renamed from: t, reason: collision with root package name */
    public int f396655t;

    /* renamed from: u, reason: collision with root package name */
    public int f396656u;

    /* renamed from: v, reason: collision with root package name */
    public String f396657v;

    /* renamed from: w, reason: collision with root package name */
    public int f396658w;

    /* renamed from: x, reason: collision with root package name */
    public int f396659x;

    /* renamed from: y, reason: collision with root package name */
    public int f396660y;

    /* renamed from: z, reason: collision with root package name */
    public int f396661z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cq)) {
            return false;
        }
        cq cqVar = (cq) fVar;
        return oy0.f.a(this.f396642d, cqVar.f396642d) && oy0.f.a(this.f396643e, cqVar.f396643e) && oy0.f.a(this.f396644f, cqVar.f396644f) && oy0.f.a(Integer.valueOf(this.f396645g), Integer.valueOf(cqVar.f396645g)) && oy0.f.a(Integer.valueOf(this.f396646h), Integer.valueOf(cqVar.f396646h)) && oy0.f.a(this.f396647i, cqVar.f396647i) && oy0.f.a(this.f396648m, cqVar.f396648m) && oy0.f.a(Integer.valueOf(this.f396649n), Integer.valueOf(cqVar.f396649n)) && oy0.f.a(Float.valueOf(this.f396650o), Float.valueOf(cqVar.f396650o)) && oy0.f.a(Float.valueOf(this.f396651p), Float.valueOf(cqVar.f396651p)) && oy0.f.a(this.f396652q, cqVar.f396652q) && oy0.f.a(Integer.valueOf(this.f396653r), Integer.valueOf(cqVar.f396653r)) && oy0.f.a(Integer.valueOf(this.f396654s), Integer.valueOf(cqVar.f396654s)) && oy0.f.a(Integer.valueOf(this.f396655t), Integer.valueOf(cqVar.f396655t)) && oy0.f.a(Integer.valueOf(this.f396656u), Integer.valueOf(cqVar.f396656u)) && oy0.f.a(this.f396657v, cqVar.f396657v) && oy0.f.a(Integer.valueOf(this.f396658w), Integer.valueOf(cqVar.f396658w)) && oy0.f.a(Integer.valueOf(this.f396659x), Integer.valueOf(cqVar.f396659x)) && oy0.f.a(Integer.valueOf(this.f396660y), Integer.valueOf(cqVar.f396660y)) && oy0.f.a(Integer.valueOf(this.f396661z), Integer.valueOf(cqVar.f396661z)) && oy0.f.a(this.A, cqVar.A) && oy0.f.a(this.B, cqVar.B) && oy0.f.a(this.C, cqVar.C) && oy0.f.a(this.D, cqVar.D) && oy0.f.a(this.E, cqVar.E) && oy0.f.a(this.F, cqVar.F) && oy0.f.a(this.G, cqVar.G) && oy0.f.a(this.H, cqVar.H) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(cqVar.I)) && oy0.f.a(this.f396641J, cqVar.f396641J) && oy0.f.a(this.K, cqVar.K) && oy0.f.a(this.L, cqVar.L) && oy0.f.a(this.M, cqVar.M) && oy0.f.a(this.N, cqVar.N);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396642d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396643e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396644f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f396645g);
            aVar.e(5, this.f396646h);
            String str4 = this.f396647i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            nh5 nh5Var = this.f396648m;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f396648m.writeFields(aVar);
            }
            aVar.e(8, this.f396649n);
            aVar.d(9, this.f396650o);
            aVar.d(10, this.f396651p);
            String str5 = this.f396652q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            aVar.e(12, this.f396653r);
            aVar.e(13, this.f396654s);
            aVar.e(14, this.f396655t);
            aVar.e(15, this.f396656u);
            String str6 = this.f396657v;
            if (str6 != null) {
                aVar.j(16, str6);
            }
            aVar.e(17, this.f396658w);
            aVar.e(18, this.f396659x);
            aVar.e(19, this.f396660y);
            aVar.e(20, this.f396661z);
            String str7 = this.A;
            if (str7 != null) {
                aVar.j(21, str7);
            }
            String str8 = this.B;
            if (str8 != null) {
                aVar.j(22, str8);
            }
            String str9 = this.C;
            if (str9 != null) {
                aVar.j(23, str9);
            }
            String str10 = this.D;
            if (str10 != null) {
                aVar.j(24, str10);
            }
            String str11 = this.E;
            if (str11 != null) {
                aVar.j(25, str11);
            }
            String str12 = this.F;
            if (str12 != null) {
                aVar.j(26, str12);
            }
            String str13 = this.G;
            if (str13 != null) {
                aVar.j(27, str13);
            }
            String str14 = this.H;
            if (str14 != null) {
                aVar.j(28, str14);
            }
            aVar.e(29, this.I);
            String str15 = this.f396641J;
            if (str15 != null) {
                aVar.j(30, str15);
            }
            String str16 = this.K;
            if (str16 != null) {
                aVar.j(31, str16);
            }
            gp3 gp3Var = this.L;
            if (gp3Var != null) {
                aVar.i(32, gp3Var.computeSize());
                this.L.writeFields(aVar);
            }
            hp3 hp3Var = this.M;
            if (hp3Var != null) {
                aVar.i(33, hp3Var.computeSize());
                this.M.writeFields(aVar);
            }
            String str17 = this.N;
            if (str17 != null) {
                aVar.j(35, str17);
            }
            return 0;
        }
        if (i16 == 1) {
            String str18 = this.f396642d;
            int iJ = str18 != null ? gl5.a.j(1, str18) + 0 : 0;
            String str19 = this.f396643e;
            if (str19 != null) {
                iJ += gl5.a.j(2, str19);
            }
            String str20 = this.f396644f;
            if (str20 != null) {
                iJ += gl5.a.j(3, str20);
            }
            int iE = iJ + gl5.a.e(4, this.f396645g) + gl5.a.e(5, this.f396646h);
            String str21 = this.f396647i;
            if (str21 != null) {
                iE += gl5.a.j(6, str21);
            }
            nh5 nh5Var2 = this.f396648m;
            if (nh5Var2 != null) {
                iE += gl5.a.i(7, nh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f396649n) + gl5.a.d(9, this.f396650o) + gl5.a.d(10, this.f396651p);
            String str22 = this.f396652q;
            if (str22 != null) {
                iE2 += gl5.a.j(11, str22);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f396653r) + gl5.a.e(13, this.f396654s) + gl5.a.e(14, this.f396655t) + gl5.a.e(15, this.f396656u);
            String str23 = this.f396657v;
            if (str23 != null) {
                iE3 += gl5.a.j(16, str23);
            }
            int iE4 = iE3 + gl5.a.e(17, this.f396658w) + gl5.a.e(18, this.f396659x) + gl5.a.e(19, this.f396660y) + gl5.a.e(20, this.f396661z);
            String str24 = this.A;
            if (str24 != null) {
                iE4 += gl5.a.j(21, str24);
            }
            String str25 = this.B;
            if (str25 != null) {
                iE4 += gl5.a.j(22, str25);
            }
            String str26 = this.C;
            if (str26 != null) {
                iE4 += gl5.a.j(23, str26);
            }
            String str27 = this.D;
            if (str27 != null) {
                iE4 += gl5.a.j(24, str27);
            }
            String str28 = this.E;
            if (str28 != null) {
                iE4 += gl5.a.j(25, str28);
            }
            String str29 = this.F;
            if (str29 != null) {
                iE4 += gl5.a.j(26, str29);
            }
            String str30 = this.G;
            if (str30 != null) {
                iE4 += gl5.a.j(27, str30);
            }
            String str31 = this.H;
            if (str31 != null) {
                iE4 += gl5.a.j(28, str31);
            }
            int iE5 = iE4 + gl5.a.e(29, this.I);
            String str32 = this.f396641J;
            if (str32 != null) {
                iE5 += gl5.a.j(30, str32);
            }
            String str33 = this.K;
            if (str33 != null) {
                iE5 += gl5.a.j(31, str33);
            }
            gp3 gp3Var2 = this.L;
            if (gp3Var2 != null) {
                iE5 += gl5.a.i(32, gp3Var2.computeSize());
            }
            hp3 hp3Var2 = this.M;
            if (hp3Var2 != null) {
                iE5 += gl5.a.i(33, hp3Var2.computeSize());
            }
            String str34 = this.N;
            return str34 != null ? iE5 + gl5.a.j(35, str34) : iE5;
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
        cq cqVar = (cq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cqVar.f396642d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cqVar.f396643e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cqVar.f396644f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cqVar.f396645g = aVar3.g(iIntValue);
                return 0;
            case 5:
                cqVar.f396646h = aVar3.g(iIntValue);
                return 0;
            case 6:
                cqVar.f396647i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    cqVar.f396648m = nh5Var3;
                }
                return 0;
            case 8:
                cqVar.f396649n = aVar3.g(iIntValue);
                return 0;
            case 9:
                cqVar.f396650o = aVar3.f(iIntValue);
                return 0;
            case 10:
                cqVar.f396651p = aVar3.f(iIntValue);
                return 0;
            case 11:
                cqVar.f396652q = aVar3.k(iIntValue);
                return 0;
            case 12:
                cqVar.f396653r = aVar3.g(iIntValue);
                return 0;
            case 13:
                cqVar.f396654s = aVar3.g(iIntValue);
                return 0;
            case 14:
                cqVar.f396655t = aVar3.g(iIntValue);
                return 0;
            case 15:
                cqVar.f396656u = aVar3.g(iIntValue);
                return 0;
            case 16:
                cqVar.f396657v = aVar3.k(iIntValue);
                return 0;
            case 17:
                cqVar.f396658w = aVar3.g(iIntValue);
                return 0;
            case 18:
                cqVar.f396659x = aVar3.g(iIntValue);
                return 0;
            case 19:
                cqVar.f396660y = aVar3.g(iIntValue);
                return 0;
            case 20:
                cqVar.f396661z = aVar3.g(iIntValue);
                return 0;
            case 21:
                cqVar.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                cqVar.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                cqVar.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                cqVar.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                cqVar.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                cqVar.F = aVar3.k(iIntValue);
                return 0;
            case 27:
                cqVar.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                cqVar.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                cqVar.I = aVar3.g(iIntValue);
                return 0;
            case 30:
                cqVar.f396641J = aVar3.k(iIntValue);
                return 0;
            case 31:
                cqVar.K = aVar3.k(iIntValue);
                return 0;
            case 32:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    gp3 gp3Var3 = new gp3();
                    if (bArr2 != null && bArr2.length > 0) {
                        gp3Var3.parseFrom(bArr2);
                    }
                    cqVar.L = gp3Var3;
                }
                return 0;
            case 33:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    hp3 hp3Var3 = new hp3();
                    if (bArr3 != null && bArr3.length > 0) {
                        hp3Var3.parseFrom(bArr3);
                    }
                    cqVar.M = hp3Var3;
                }
                return 0;
            case 34:
            default:
                return -1;
            case 35:
                cqVar.N = aVar3.k(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f396642d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "ClientImgId", str, false);
            eVar.d(jSONObject, "FromUserName", this.f396643e, false);
            eVar.d(jSONObject, "ToUserName", this.f396644f, false);
            eVar.d(jSONObject, "ThumbHeight", Integer.valueOf(this.f396645g), false);
            eVar.d(jSONObject, "ThumbWidth", Integer.valueOf(this.f396646h), false);
            eVar.d(jSONObject, "MsgSource", this.f396647i, false);
            eVar.d(jSONObject, "ClientStat", this.f396648m, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f396649n), false);
            eVar.d(jSONObject, "Longitude", Float.valueOf(this.f396650o), false);
            eVar.d(jSONObject, "Latitude", Float.valueOf(this.f396651p), false);
            eVar.d(jSONObject, "AttachedContent", this.f396652q, false);
            eVar.d(jSONObject, "MidHeight", Integer.valueOf(this.f396653r), false);
            eVar.d(jSONObject, "MidWidth", Integer.valueOf(this.f396654s), false);
            eVar.d(jSONObject, "HDHeight", Integer.valueOf(this.f396655t), false);
            eVar.d(jSONObject, "HDWidth", Integer.valueOf(this.f396656u), false);
            eVar.d(jSONObject, "AESKey", this.f396657v, false);
            eVar.d(jSONObject, "EncryVer", Integer.valueOf(this.f396658w), false);
            eVar.d(jSONObject, "CRC32", Integer.valueOf(this.f396659x), false);
            eVar.d(jSONObject, "MsgForwardType", Integer.valueOf(this.f396660y), false);
            eVar.d(jSONObject, "Source", Integer.valueOf(this.f396661z), false);
            eVar.d(jSONObject, "AppId", this.A, false);
            eVar.d(jSONObject, "MessageAction", this.B, false);
            eVar.d(jSONObject, "MessageExt", this.C, false);
            eVar.d(jSONObject, "MediaTagName", this.D, false);
            eVar.d(jSONObject, "SendMsgTicket", this.E, false);
            eVar.d(jSONObject, "PlatformSignature", this.F, false);
            eVar.d(jSONObject, "ImgDataHash", this.G, false);
            eVar.d(jSONObject, "ImgSourceUrl", this.H, false);
            eVar.d(jSONObject, "NoCommit", Integer.valueOf(this.I), false);
            eVar.d(jSONObject, "RawMd5", this.f396641J, false);
            eVar.d(jSONObject, "OriginSourceMd5", this.K, false);
            eVar.d(jSONObject, "ImgSourceInfo", this.L, false);
            eVar.d(jSONObject, "ImgWxaInfo", this.M, false);
            eVar.d(jSONObject, "SecHashInfoBase64", this.N, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
