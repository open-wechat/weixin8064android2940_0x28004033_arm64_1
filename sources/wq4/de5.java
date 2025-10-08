package wq4;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class de5 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public int C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J */
    public int f397311J;
    public String K;
    public int L;
    public int M;
    public String N;
    public int P;
    public String Q;
    public String R;
    public String S;
    public String T;

    /* renamed from: d */
    public int f397312d;

    /* renamed from: e */
    public String f397313e;

    /* renamed from: f */
    public String f397314f;

    /* renamed from: g */
    public long f397315g;

    /* renamed from: h */
    public String f397316h;

    /* renamed from: i */
    public int f397317i;

    /* renamed from: m */
    public int f397318m;

    /* renamed from: n */
    public int f397319n;

    /* renamed from: o */
    public long f397320o;

    /* renamed from: p */
    public int f397321p;

    /* renamed from: q */
    public String f397322q;

    /* renamed from: r */
    public int f397323r;

    /* renamed from: s */
    public String f397324s;

    /* renamed from: t */
    public String f397325t;

    /* renamed from: u */
    public int f397326u;

    /* renamed from: v */
    public int f397327v;

    /* renamed from: w */
    public int f397328w;

    /* renamed from: x */
    public String f397329x;

    /* renamed from: y */
    public int f397330y;

    /* renamed from: z */
    public int f397331z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof de5)) {
            return false;
        }
        de5 de5Var = (de5) fVar;
        return oy0.f.a(Integer.valueOf(this.f397312d), Integer.valueOf(de5Var.f397312d)) && oy0.f.a(this.f397313e, de5Var.f397313e) && oy0.f.a(this.f397314f, de5Var.f397314f) && oy0.f.a(Long.valueOf(this.f397315g), Long.valueOf(de5Var.f397315g)) && oy0.f.a(this.f397316h, de5Var.f397316h) && oy0.f.a(Integer.valueOf(this.f397317i), Integer.valueOf(de5Var.f397317i)) && oy0.f.a(Integer.valueOf(this.f397318m), Integer.valueOf(de5Var.f397318m)) && oy0.f.a(Integer.valueOf(this.f397319n), Integer.valueOf(de5Var.f397319n)) && oy0.f.a(Long.valueOf(this.f397320o), Long.valueOf(de5Var.f397320o)) && oy0.f.a(Integer.valueOf(this.f397321p), Integer.valueOf(de5Var.f397321p)) && oy0.f.a(this.f397322q, de5Var.f397322q) && oy0.f.a(Integer.valueOf(this.f397323r), Integer.valueOf(de5Var.f397323r)) && oy0.f.a(this.f397324s, de5Var.f397324s) && oy0.f.a(this.f397325t, de5Var.f397325t) && oy0.f.a(Integer.valueOf(this.f397326u), Integer.valueOf(de5Var.f397326u)) && oy0.f.a(Integer.valueOf(this.f397327v), Integer.valueOf(de5Var.f397327v)) && oy0.f.a(Integer.valueOf(this.f397328w), Integer.valueOf(de5Var.f397328w)) && oy0.f.a(this.f397329x, de5Var.f397329x) && oy0.f.a(Integer.valueOf(this.f397330y), Integer.valueOf(de5Var.f397330y)) && oy0.f.a(Integer.valueOf(this.f397331z), Integer.valueOf(de5Var.f397331z)) && oy0.f.a(this.A, de5Var.A) && oy0.f.a(this.B, de5Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(de5Var.C)) && oy0.f.a(this.D, de5Var.D) && oy0.f.a(this.E, de5Var.E) && oy0.f.a(this.F, de5Var.F) && oy0.f.a(this.G, de5Var.G) && oy0.f.a(this.H, de5Var.H) && oy0.f.a(this.I, de5Var.I) && oy0.f.a(Integer.valueOf(this.f397311J), Integer.valueOf(de5Var.f397311J)) && oy0.f.a(this.K, de5Var.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(de5Var.L)) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(de5Var.M)) && oy0.f.a(this.N, de5Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(de5Var.P)) && oy0.f.a(this.Q, de5Var.Q) && oy0.f.a(this.R, de5Var.R) && oy0.f.a(this.S, de5Var.S) && oy0.f.a(this.T, de5Var.T);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397312d);
            String str = this.f397313e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f397314f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f397315g);
            String str3 = this.f397316h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f397317i);
            aVar.e(7, this.f397318m);
            aVar.e(8, this.f397319n);
            aVar.h(9, this.f397320o);
            aVar.e(10, this.f397321p);
            String str4 = this.f397322q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            aVar.e(12, this.f397323r);
            String str5 = this.f397324s;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f397325t;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            aVar.e(15, this.f397326u);
            aVar.e(16, this.f397327v);
            aVar.e(17, this.f397328w);
            String str7 = this.f397329x;
            if (str7 != null) {
                aVar.j(18, str7);
            }
            aVar.e(19, this.f397330y);
            aVar.e(20, this.f397331z);
            String str8 = this.A;
            if (str8 != null) {
                aVar.j(21, str8);
            }
            String str9 = this.B;
            if (str9 != null) {
                aVar.j(22, str9);
            }
            aVar.e(23, this.C);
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
            String str15 = this.I;
            if (str15 != null) {
                aVar.j(29, str15);
            }
            aVar.e(30, this.f397311J);
            String str16 = this.K;
            if (str16 != null) {
                aVar.j(31, str16);
            }
            aVar.e(32, this.L);
            aVar.e(33, this.M);
            String str17 = this.N;
            if (str17 != null) {
                aVar.j(34, str17);
            }
            aVar.e(35, this.P);
            String str18 = this.Q;
            if (str18 != null) {
                aVar.j(36, str18);
            }
            String str19 = this.R;
            if (str19 != null) {
                aVar.j(37, str19);
            }
            String str20 = this.S;
            if (str20 != null) {
                aVar.j(38, str20);
            }
            String str21 = this.T;
            if (str21 != null) {
                aVar.j(39, str21);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397312d) + 0;
            String str22 = this.f397313e;
            if (str22 != null) {
                iE += gl5.a.j(2, str22);
            }
            String str23 = this.f397314f;
            if (str23 != null) {
                iE += gl5.a.j(3, str23);
            }
            int iH = iE + gl5.a.h(4, this.f397315g);
            String str24 = this.f397316h;
            if (str24 != null) {
                iH += gl5.a.j(5, str24);
            }
            int iE2 = iH + gl5.a.e(6, this.f397317i) + gl5.a.e(7, this.f397318m) + gl5.a.e(8, this.f397319n) + gl5.a.h(9, this.f397320o) + gl5.a.e(10, this.f397321p);
            String str25 = this.f397322q;
            if (str25 != null) {
                iE2 += gl5.a.j(11, str25);
            }
            int iE3 = iE2 + gl5.a.e(12, this.f397323r);
            String str26 = this.f397324s;
            if (str26 != null) {
                iE3 += gl5.a.j(13, str26);
            }
            String str27 = this.f397325t;
            if (str27 != null) {
                iE3 += gl5.a.j(14, str27);
            }
            int iE4 = iE3 + gl5.a.e(15, this.f397326u) + gl5.a.e(16, this.f397327v) + gl5.a.e(17, this.f397328w);
            String str28 = this.f397329x;
            if (str28 != null) {
                iE4 += gl5.a.j(18, str28);
            }
            int iE5 = iE4 + gl5.a.e(19, this.f397330y) + gl5.a.e(20, this.f397331z);
            String str29 = this.A;
            if (str29 != null) {
                iE5 += gl5.a.j(21, str29);
            }
            String str30 = this.B;
            if (str30 != null) {
                iE5 += gl5.a.j(22, str30);
            }
            int iE6 = iE5 + gl5.a.e(23, this.C);
            String str31 = this.D;
            if (str31 != null) {
                iE6 += gl5.a.j(24, str31);
            }
            String str32 = this.E;
            if (str32 != null) {
                iE6 += gl5.a.j(25, str32);
            }
            String str33 = this.F;
            if (str33 != null) {
                iE6 += gl5.a.j(26, str33);
            }
            String str34 = this.G;
            if (str34 != null) {
                iE6 += gl5.a.j(27, str34);
            }
            String str35 = this.H;
            if (str35 != null) {
                iE6 += gl5.a.j(28, str35);
            }
            String str36 = this.I;
            if (str36 != null) {
                iE6 += gl5.a.j(29, str36);
            }
            int iE7 = iE6 + gl5.a.e(30, this.f397311J);
            String str37 = this.K;
            if (str37 != null) {
                iE7 += gl5.a.j(31, str37);
            }
            int iE8 = iE7 + gl5.a.e(32, this.L) + gl5.a.e(33, this.M);
            String str38 = this.N;
            if (str38 != null) {
                iE8 += gl5.a.j(34, str38);
            }
            int iE9 = iE8 + gl5.a.e(35, this.P);
            String str39 = this.Q;
            if (str39 != null) {
                iE9 += gl5.a.j(36, str39);
            }
            String str40 = this.R;
            if (str40 != null) {
                iE9 += gl5.a.j(37, str40);
            }
            String str41 = this.S;
            if (str41 != null) {
                iE9 += gl5.a.j(38, str41);
            }
            String str42 = this.T;
            return str42 != null ? iE9 + gl5.a.j(39, str42) : iE9;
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
        de5 de5Var = (de5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                de5Var.f397312d = aVar3.g(iIntValue);
                return 0;
            case 2:
                de5Var.f397313e = aVar3.k(iIntValue);
                return 0;
            case 3:
                de5Var.f397314f = aVar3.k(iIntValue);
                return 0;
            case 4:
                de5Var.f397315g = aVar3.i(iIntValue);
                return 0;
            case 5:
                de5Var.f397316h = aVar3.k(iIntValue);
                return 0;
            case 6:
                de5Var.f397317i = aVar3.g(iIntValue);
                return 0;
            case 7:
                de5Var.f397318m = aVar3.g(iIntValue);
                return 0;
            case 8:
                de5Var.f397319n = aVar3.g(iIntValue);
                return 0;
            case 9:
                de5Var.f397320o = aVar3.i(iIntValue);
                return 0;
            case 10:
                de5Var.f397321p = aVar3.g(iIntValue);
                return 0;
            case 11:
                de5Var.f397322q = aVar3.k(iIntValue);
                return 0;
            case 12:
                de5Var.f397323r = aVar3.g(iIntValue);
                return 0;
            case 13:
                de5Var.f397324s = aVar3.k(iIntValue);
                return 0;
            case 14:
                de5Var.f397325t = aVar3.k(iIntValue);
                return 0;
            case 15:
                de5Var.f397326u = aVar3.g(iIntValue);
                return 0;
            case 16:
                de5Var.f397327v = aVar3.g(iIntValue);
                return 0;
            case 17:
                de5Var.f397328w = aVar3.g(iIntValue);
                return 0;
            case 18:
                de5Var.f397329x = aVar3.k(iIntValue);
                return 0;
            case 19:
                de5Var.f397330y = aVar3.g(iIntValue);
                return 0;
            case 20:
                de5Var.f397331z = aVar3.g(iIntValue);
                return 0;
            case 21:
                de5Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                de5Var.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                de5Var.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                de5Var.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                de5Var.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                de5Var.F = aVar3.k(iIntValue);
                return 0;
            case 27:
                de5Var.G = aVar3.k(iIntValue);
                return 0;
            case 28:
                de5Var.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                de5Var.I = aVar3.k(iIntValue);
                return 0;
            case 30:
                de5Var.f397311J = aVar3.g(iIntValue);
                return 0;
            case 31:
                de5Var.K = aVar3.k(iIntValue);
                return 0;
            case 32:
                de5Var.L = aVar3.g(iIntValue);
                return 0;
            case 33:
                de5Var.M = aVar3.g(iIntValue);
                return 0;
            case 34:
                de5Var.N = aVar3.k(iIntValue);
                return 0;
            case 35:
                de5Var.P = aVar3.g(iIntValue);
                return 0;
            case 36:
                de5Var.Q = aVar3.k(iIntValue);
                return 0;
            case 37:
                de5Var.R = aVar3.k(iIntValue);
                return 0;
            case 38:
                de5Var.S = aVar3.k(iIntValue);
                return 0;
            case 39:
                de5Var.T = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f397312d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Scene", numValueOf, false);
            eVar.d(jSONObject, "SearchId", this.f397313e, false);
            eVar.d(jSONObject, "RecommendId", this.f397314f, false);
            eVar.d(jSONObject, "BusinessType", Long.valueOf(this.f397315g), false);
            eVar.d(jSONObject, "DocId", this.f397316h, false);
            eVar.d(jSONObject, "DocPos", Integer.valueOf(this.f397317i), false);
            eVar.d(jSONObject, "TypePos", Integer.valueOf(this.f397318m), false);
            eVar.d(jSONObject, "IsHomePage", Integer.valueOf(this.f397319n), false);
            eVar.d(jSONObject, "Timestamp", Long.valueOf(this.f397320o), false);
            eVar.d(jSONObject, "Expand1", Integer.valueOf(this.f397321p), false);
            eVar.d(jSONObject, "SuggestionId", this.f397322q, false);
            eVar.d(jSONObject, "ClickType", Integer.valueOf(this.f397323r), false);
            eVar.d(jSONObject, "Expand2", this.f397324s, false);
            eVar.d(jSONObject, "LogString", this.f397325t, false);
            eVar.d(jSONObject, "ClickSource", Integer.valueOf(this.f397326u), false);
            eVar.d(jSONObject, "SceneActionType", Integer.valueOf(this.f397327v), false);
            eVar.d(jSONObject, "H5Version", Integer.valueOf(this.f397328w), false);
            eVar.d(jSONObject, "Query", this.f397329x, false);
            eVar.d(jSONObject, "ResultType", Integer.valueOf(this.f397330y), false);
            eVar.d(jSONObject, "WeAppH5Version", Integer.valueOf(this.f397331z), false);
            eVar.d(jSONObject, "JumpUrl", this.A, false);
            eVar.d(jSONObject, "SessionId", this.B, false);
            eVar.d(jSONObject, "ItemType", Integer.valueOf(this.C), false);
            eVar.d(jSONObject, "Expand", this.D, false);
            eVar.d(jSONObject, "Title", this.E, false);
            eVar.d(jSONObject, "BizName", this.F, false);
            eVar.d(jSONObject, "ClickZone", this.G, false);
            eVar.d(jSONObject, "NetType", this.H, false);
            eVar.d(jSONObject, "RequestId", this.I, false);
            eVar.d(jSONObject, "Channelid", Integer.valueOf(this.f397311J), false);
            eVar.d(jSONObject, "ClickContent", this.K, false);
            eVar.d(jSONObject, "ReqSubType", Integer.valueOf(this.L), false);
            eVar.d(jSONObject, "ResultSubType", Integer.valueOf(this.M), false);
            eVar.d(jSONObject, "ParentSearchId", this.N, false);
            eVar.d(jSONObject, "ReqBusinessType", Integer.valueOf(this.P), false);
            eVar.d(jSONObject, "BoxId", this.Q, false);
            eVar.d(jSONObject, "CdnHttpHead", this.R, false);
            eVar.d(jSONObject, "VideoUrl", this.S, false);
            eVar.d(jSONObject, "ByPass", this.T, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
