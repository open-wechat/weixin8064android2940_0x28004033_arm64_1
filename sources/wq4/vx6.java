package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class vx6 extends com.tencent.mm.protobuf.f {
    public String A;
    public com.tencent.mm.protobuf.g B;
    public pv5 C;
    public s70 D;
    public dx4 E;
    public int F;
    public m00 G;
    public s66 H;

    /* renamed from: d, reason: collision with root package name */
    public int f412941d;

    /* renamed from: e, reason: collision with root package name */
    public String f412942e;

    /* renamed from: f, reason: collision with root package name */
    public int f412943f;

    /* renamed from: g, reason: collision with root package name */
    public long f412944g;

    /* renamed from: h, reason: collision with root package name */
    public int f412945h;

    /* renamed from: i, reason: collision with root package name */
    public sv3 f412946i;

    /* renamed from: n, reason: collision with root package name */
    public int f412948n;

    /* renamed from: o, reason: collision with root package name */
    public String f412949o;

    /* renamed from: p, reason: collision with root package name */
    public int f412950p;

    /* renamed from: q, reason: collision with root package name */
    public String f412951q;

    /* renamed from: r, reason: collision with root package name */
    public String f412952r;

    /* renamed from: s, reason: collision with root package name */
    public int f412953s;

    /* renamed from: v, reason: collision with root package name */
    public v66 f412956v;

    /* renamed from: y, reason: collision with root package name */
    public String f412959y;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412960z;

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f412947m = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public LinkedList f412954t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public int f412955u = 2;

    /* renamed from: w, reason: collision with root package name */
    public LinkedList f412957w = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public LinkedList f412958x = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vx6)) {
            return false;
        }
        vx6 vx6Var = (vx6) fVar;
        return oy0.f.a(Integer.valueOf(this.f412941d), Integer.valueOf(vx6Var.f412941d)) && oy0.f.a(this.f412942e, vx6Var.f412942e) && oy0.f.a(Integer.valueOf(this.f412943f), Integer.valueOf(vx6Var.f412943f)) && oy0.f.a(Long.valueOf(this.f412944g), Long.valueOf(vx6Var.f412944g)) && oy0.f.a(Integer.valueOf(this.f412945h), Integer.valueOf(vx6Var.f412945h)) && oy0.f.a(this.f412946i, vx6Var.f412946i) && oy0.f.a(this.f412947m, vx6Var.f412947m) && oy0.f.a(Integer.valueOf(this.f412948n), Integer.valueOf(vx6Var.f412948n)) && oy0.f.a(this.f412949o, vx6Var.f412949o) && oy0.f.a(Integer.valueOf(this.f412950p), Integer.valueOf(vx6Var.f412950p)) && oy0.f.a(this.f412951q, vx6Var.f412951q) && oy0.f.a(this.f412952r, vx6Var.f412952r) && oy0.f.a(Integer.valueOf(this.f412953s), Integer.valueOf(vx6Var.f412953s)) && oy0.f.a(this.f412954t, vx6Var.f412954t) && oy0.f.a(Integer.valueOf(this.f412955u), Integer.valueOf(vx6Var.f412955u)) && oy0.f.a(this.f412956v, vx6Var.f412956v) && oy0.f.a(this.f412957w, vx6Var.f412957w) && oy0.f.a(this.f412958x, vx6Var.f412958x) && oy0.f.a(this.f412959y, vx6Var.f412959y) && oy0.f.a(this.f412960z, vx6Var.f412960z) && oy0.f.a(this.A, vx6Var.A) && oy0.f.a(this.B, vx6Var.B) && oy0.f.a(this.C, vx6Var.C) && oy0.f.a(this.D, vx6Var.D) && oy0.f.a(this.E, vx6Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(vx6Var.F)) && oy0.f.a(this.G, vx6Var.G) && oy0.f.a(this.H, vx6Var.H);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412941d);
            String str = this.f412942e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f412943f);
            aVar.h(4, this.f412944g);
            aVar.e(5, this.f412945h);
            sv3 sv3Var = this.f412946i;
            if (sv3Var != null) {
                aVar.i(6, sv3Var.computeSize());
                this.f412946i.writeFields(aVar);
            }
            aVar.g(7, 8, this.f412947m);
            aVar.e(8, this.f412948n);
            String str2 = this.f412949o;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            aVar.e(10, this.f412950p);
            String str3 = this.f412951q;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            String str4 = this.f412952r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.e(13, this.f412953s);
            aVar.g(14, 1, this.f412954t);
            aVar.e(15, this.f412955u);
            v66 v66Var = this.f412956v;
            if (v66Var != null) {
                aVar.i(16, v66Var.computeSize());
                this.f412956v.writeFields(aVar);
            }
            aVar.g(17, 8, this.f412957w);
            aVar.g(18, 8, this.f412958x);
            String str5 = this.f412959y;
            if (str5 != null) {
                aVar.j(19, str5);
            }
            com.tencent.mm.protobuf.g gVar = this.f412960z;
            if (gVar != null) {
                aVar.b(20, gVar);
            }
            String str6 = this.A;
            if (str6 != null) {
                aVar.j(21, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.B;
            if (gVar2 != null) {
                aVar.b(22, gVar2);
            }
            pv5 pv5Var = this.C;
            if (pv5Var != null) {
                aVar.i(23, pv5Var.computeSize());
                this.C.writeFields(aVar);
            }
            s70 s70Var = this.D;
            if (s70Var != null) {
                aVar.i(24, s70Var.computeSize());
                this.D.writeFields(aVar);
            }
            dx4 dx4Var = this.E;
            if (dx4Var != null) {
                aVar.i(25, dx4Var.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.e(26, this.F);
            m00 m00Var = this.G;
            if (m00Var != null) {
                aVar.i(27, m00Var.computeSize());
                this.G.writeFields(aVar);
            }
            s66 s66Var = this.H;
            if (s66Var != null) {
                aVar.i(28, s66Var.computeSize());
                this.H.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412941d) + 0;
            String str7 = this.f412942e;
            if (str7 != null) {
                iE += gl5.a.j(2, str7);
            }
            int iE2 = iE + gl5.a.e(3, this.f412943f) + gl5.a.h(4, this.f412944g) + gl5.a.e(5, this.f412945h);
            sv3 sv3Var2 = this.f412946i;
            if (sv3Var2 != null) {
                iE2 += gl5.a.i(6, sv3Var2.computeSize());
            }
            int iG = iE2 + gl5.a.g(7, 8, this.f412947m) + gl5.a.e(8, this.f412948n);
            String str8 = this.f412949o;
            if (str8 != null) {
                iG += gl5.a.j(9, str8);
            }
            int iE3 = iG + gl5.a.e(10, this.f412950p);
            String str9 = this.f412951q;
            if (str9 != null) {
                iE3 += gl5.a.j(11, str9);
            }
            String str10 = this.f412952r;
            if (str10 != null) {
                iE3 += gl5.a.j(12, str10);
            }
            int iE4 = iE3 + gl5.a.e(13, this.f412953s) + gl5.a.g(14, 1, this.f412954t) + gl5.a.e(15, this.f412955u);
            v66 v66Var2 = this.f412956v;
            if (v66Var2 != null) {
                iE4 += gl5.a.i(16, v66Var2.computeSize());
            }
            int iG2 = iE4 + gl5.a.g(17, 8, this.f412957w) + gl5.a.g(18, 8, this.f412958x);
            String str11 = this.f412959y;
            if (str11 != null) {
                iG2 += gl5.a.j(19, str11);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f412960z;
            if (gVar3 != null) {
                iG2 += gl5.a.b(20, gVar3);
            }
            String str12 = this.A;
            if (str12 != null) {
                iG2 += gl5.a.j(21, str12);
            }
            com.tencent.mm.protobuf.g gVar4 = this.B;
            if (gVar4 != null) {
                iG2 += gl5.a.b(22, gVar4);
            }
            pv5 pv5Var2 = this.C;
            if (pv5Var2 != null) {
                iG2 += gl5.a.i(23, pv5Var2.computeSize());
            }
            s70 s70Var2 = this.D;
            if (s70Var2 != null) {
                iG2 += gl5.a.i(24, s70Var2.computeSize());
            }
            dx4 dx4Var2 = this.E;
            if (dx4Var2 != null) {
                iG2 += gl5.a.i(25, dx4Var2.computeSize());
            }
            int iE5 = iG2 + gl5.a.e(26, this.F);
            m00 m00Var2 = this.G;
            if (m00Var2 != null) {
                iE5 += gl5.a.i(27, m00Var2.computeSize());
            }
            s66 s66Var2 = this.H;
            return s66Var2 != null ? iE5 + gl5.a.i(28, s66Var2.computeSize()) : iE5;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f412947m.clear();
            this.f412954t.clear();
            this.f412957w.clear();
            this.f412958x.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        vx6 vx6Var = (vx6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vx6Var.f412941d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vx6Var.f412942e = aVar3.k(iIntValue);
                return 0;
            case 3:
                vx6Var.f412943f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vx6Var.f412944g = aVar3.i(iIntValue);
                return 0;
            case 5:
                vx6Var.f412945h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    sv3 sv3Var3 = new sv3();
                    if (bArr2 != null && bArr2.length > 0) {
                        sv3Var3.parseFrom(bArr2);
                    }
                    vx6Var.f412946i = sv3Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ej6 ej6Var = new ej6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ej6Var.parseFrom(bArr3);
                    }
                    vx6Var.f412947m.add(ej6Var);
                }
                return 0;
            case 8:
                vx6Var.f412948n = aVar3.g(iIntValue);
                return 0;
            case 9:
                vx6Var.f412949o = aVar3.k(iIntValue);
                return 0;
            case 10:
                vx6Var.f412950p = aVar3.g(iIntValue);
                return 0;
            case 11:
                vx6Var.f412951q = aVar3.k(iIntValue);
                return 0;
            case 12:
                vx6Var.f412952r = aVar3.k(iIntValue);
                return 0;
            case 13:
                vx6Var.f412953s = aVar3.g(iIntValue);
                return 0;
            case 14:
                vx6Var.f412954t.add(aVar3.k(iIntValue));
                return 0;
            case 15:
                vx6Var.f412955u = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    v66 v66Var3 = new v66();
                    if (bArr4 != null && bArr4.length > 0) {
                        v66Var3.parseFrom(bArr4);
                    }
                    vx6Var.f412956v = v66Var3;
                }
                return 0;
            case 17:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    t20 t20Var = new t20();
                    if (bArr5 != null && bArr5.length > 0) {
                        t20Var.parseFrom(bArr5);
                    }
                    vx6Var.f412957w.add(t20Var);
                }
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    ql4 ql4Var = new ql4();
                    if (bArr6 != null && bArr6.length > 0) {
                        ql4Var.parseFrom(bArr6);
                    }
                    vx6Var.f412958x.add(ql4Var);
                }
                return 0;
            case 19:
                vx6Var.f412959y = aVar3.k(iIntValue);
                return 0;
            case 20:
                vx6Var.f412960z = aVar3.d(iIntValue);
                return 0;
            case 21:
                vx6Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                vx6Var.B = aVar3.d(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    pv5 pv5Var3 = new pv5();
                    if (bArr7 != null && bArr7.length > 0) {
                        pv5Var3.parseFrom(bArr7);
                    }
                    vx6Var.C = pv5Var3;
                }
                return 0;
            case 24:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    s70 s70Var3 = new s70();
                    if (bArr8 != null && bArr8.length > 0) {
                        s70Var3.parseFrom(bArr8);
                    }
                    vx6Var.D = s70Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    dx4 dx4Var3 = new dx4();
                    if (bArr9 != null && bArr9.length > 0) {
                        dx4Var3.parseFrom(bArr9);
                    }
                    vx6Var.E = dx4Var3;
                }
                return 0;
            case 26:
                vx6Var.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i37);
                    m00 m00Var3 = new m00();
                    if (bArr10 != null && bArr10.length > 0) {
                        m00Var3.parseFrom(bArr10);
                    }
                    vx6Var.G = m00Var3;
                }
                return 0;
            case 28:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i38);
                    s66 s66Var3 = new s66();
                    if (bArr11 != null && bArr11.length > 0) {
                        s66Var3.parseFrom(bArr11);
                    }
                    vx6Var.H = s66Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f412941d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "IsHomePage", numValueOf, false);
            eVar.d(jSONObject, "Keyword", this.f412942e, false);
            eVar.d(jSONObject, "Offset", Integer.valueOf(this.f412943f), false);
            eVar.d(jSONObject, "BusinessType", Long.valueOf(this.f412944g), false);
            eVar.d(jSONObject, "CliVersion", Integer.valueOf(this.f412945h), false);
            eVar.d(jSONObject, "Location", this.f412946i, false);
            eVar.d(jSONObject, "MatchUserList", this.f412947m, false);
            eVar.d(jSONObject, "Scene", Integer.valueOf(this.f412948n), false);
            eVar.d(jSONObject, "SearchID", this.f412949o, false);
            eVar.d(jSONObject, "SceneActionType", Integer.valueOf(this.f412950p), false);
            eVar.d(jSONObject, "SugID", this.f412951q, false);
            eVar.d(jSONObject, "PrefixSug", this.f412952r, false);
            eVar.d(jSONObject, "SugType", Integer.valueOf(this.f412953s), false);
            eVar.d(jSONObject, "PrefixQuery", this.f412954t, false);
            eVar.d(jSONObject, "DisplayPattern", Integer.valueOf(this.f412955u), false);
            eVar.d(jSONObject, "TagInfo", this.f412956v, false);
            eVar.d(jSONObject, "ExtReqParams", this.f412957w, false);
            eVar.d(jSONObject, "NumConditions", this.f412958x, false);
            eVar.d(jSONObject, "Language", this.f412959y, false);
            eVar.d(jSONObject, "WeAppCtrlInfo", this.f412960z, false);
            eVar.d(jSONObject, "SessionID", this.A, false);
            eVar.d(jSONObject, "BoxCtrlInfo", this.B, false);
            eVar.d(jSONObject, gl.na.TABLE_NAME, this.C, false);
            eVar.d(jSONObject, "DebugCtrlInfo", this.D, false);
            eVar.d(jSONObject, "PoiInfo", this.E, false);
            eVar.d(jSONObject, "DarkMode", Integer.valueOf(this.F), false);
            eVar.d(jSONObject, "ChildMode", this.G, false);
            eVar.d(jSONObject, "TagExtInfo", this.H, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
