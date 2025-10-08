package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cr2 extends df5 {
    public a02 A;
    public String B;
    public String C;
    public com.tencent.mm.protobuf.g D;
    public int E;

    /* renamed from: d */
    public rq0 f396687d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f396688e;

    /* renamed from: f */
    public float f396689f;

    /* renamed from: g */
    public float f396690g;

    /* renamed from: h */
    public is0 f396691h;

    /* renamed from: i */
    public lh1 f396692i;

    /* renamed from: m */
    public int f396693m;

    /* renamed from: n */
    public mp2 f396694n;

    /* renamed from: q */
    public int f396697q;

    /* renamed from: r */
    public y71 f396698r;

    /* renamed from: s */
    public int f396699s;

    /* renamed from: t */
    public si2 f396700t;

    /* renamed from: u */
    public String f396701u;

    /* renamed from: v */
    public jg1 f396702v;

    /* renamed from: w */
    public int f396703w;

    /* renamed from: x */
    public long f396704x;

    /* renamed from: z */
    public i52 f396706z;

    /* renamed from: o */
    public final LinkedList f396695o = new LinkedList();

    /* renamed from: p */
    public final LinkedList f396696p = new LinkedList();

    /* renamed from: y */
    public LinkedList f396705y = new LinkedList();

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 10200;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderthemelivestream";
        lVar.f66574a = this;
        lVar.f66575b = new dr2();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
        iVarAa.k(oVarA);
        return iVarAa;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cr2)) {
            return false;
        }
        cr2 cr2Var = (cr2) fVar;
        return oy0.f.a(this.BaseRequest, cr2Var.BaseRequest) && oy0.f.a(this.f396687d, cr2Var.f396687d) && oy0.f.a(this.f396688e, cr2Var.f396688e) && oy0.f.a(Float.valueOf(this.f396689f), Float.valueOf(cr2Var.f396689f)) && oy0.f.a(Float.valueOf(this.f396690g), Float.valueOf(cr2Var.f396690g)) && oy0.f.a(this.f396691h, cr2Var.f396691h) && oy0.f.a(this.f396692i, cr2Var.f396692i) && oy0.f.a(Integer.valueOf(this.f396693m), Integer.valueOf(cr2Var.f396693m)) && oy0.f.a(this.f396694n, cr2Var.f396694n) && oy0.f.a(this.f396695o, cr2Var.f396695o) && oy0.f.a(this.f396696p, cr2Var.f396696p) && oy0.f.a(Integer.valueOf(this.f396697q), Integer.valueOf(cr2Var.f396697q)) && oy0.f.a(this.f396698r, cr2Var.f396698r) && oy0.f.a(Integer.valueOf(this.f396699s), Integer.valueOf(cr2Var.f396699s)) && oy0.f.a(this.f396700t, cr2Var.f396700t) && oy0.f.a(this.f396701u, cr2Var.f396701u) && oy0.f.a(this.f396702v, cr2Var.f396702v) && oy0.f.a(Integer.valueOf(this.f396703w), Integer.valueOf(cr2Var.f396703w)) && oy0.f.a(Long.valueOf(this.f396704x), Long.valueOf(cr2Var.f396704x)) && oy0.f.a(this.f396705y, cr2Var.f396705y) && oy0.f.a(this.f396706z, cr2Var.f396706z) && oy0.f.a(this.A, cr2Var.A) && oy0.f.a(this.B, cr2Var.B) && oy0.f.a(this.C, cr2Var.C) && oy0.f.a(this.D, cr2Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(cr2Var.E));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396696p;
        LinkedList linkedList2 = this.f396695o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            rq0 rq0Var = this.f396687d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f396687d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f396688e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.d(4, this.f396689f);
            aVar.d(5, this.f396690g);
            is0 is0Var = this.f396691h;
            if (is0Var != null) {
                aVar.i(6, is0Var.computeSize());
                this.f396691h.writeFields(aVar);
            }
            lh1 lh1Var = this.f396692i;
            if (lh1Var != null) {
                aVar.i(7, lh1Var.computeSize());
                this.f396692i.writeFields(aVar);
            }
            aVar.e(8, this.f396693m);
            mp2 mp2Var = this.f396694n;
            if (mp2Var != null) {
                aVar.i(9, mp2Var.computeSize());
                this.f396694n.writeFields(aVar);
            }
            aVar.g(10, 8, linkedList2);
            aVar.g(11, 8, linkedList);
            aVar.e(12, this.f396697q);
            y71 y71Var = this.f396698r;
            if (y71Var != null) {
                aVar.i(13, y71Var.computeSize());
                this.f396698r.writeFields(aVar);
            }
            aVar.e(14, this.f396699s);
            si2 si2Var = this.f396700t;
            if (si2Var != null) {
                aVar.i(15, si2Var.computeSize());
                this.f396700t.writeFields(aVar);
            }
            String str = this.f396701u;
            if (str != null) {
                aVar.j(16, str);
            }
            jg1 jg1Var = this.f396702v;
            if (jg1Var != null) {
                aVar.i(17, jg1Var.computeSize());
                this.f396702v.writeFields(aVar);
            }
            aVar.e(18, this.f396703w);
            aVar.h(19, this.f396704x);
            aVar.g(20, 8, this.f396705y);
            i52 i52Var = this.f396706z;
            if (i52Var != null) {
                aVar.i(21, i52Var.computeSize());
                this.f396706z.writeFields(aVar);
            }
            a02 a02Var = this.A;
            if (a02Var != null) {
                aVar.i(22, a02Var.computeSize());
                this.A.writeFields(aVar);
            }
            String str2 = this.B;
            if (str2 != null) {
                aVar.j(23, str2);
            }
            String str3 = this.C;
            if (str3 != null) {
                aVar.j(24, str3);
            }
            com.tencent.mm.protobuf.g gVar2 = this.D;
            if (gVar2 != null) {
                aVar.b(25, gVar2);
            }
            aVar.e(26, this.E);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            rq0 rq0Var2 = this.f396687d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.f396688e;
            if (gVar3 != null) {
                i17 += gl5.a.b(3, gVar3);
            }
            int iD = i17 + gl5.a.d(4, this.f396689f) + gl5.a.d(5, this.f396690g);
            is0 is0Var2 = this.f396691h;
            if (is0Var2 != null) {
                iD += gl5.a.i(6, is0Var2.computeSize());
            }
            lh1 lh1Var2 = this.f396692i;
            if (lh1Var2 != null) {
                iD += gl5.a.i(7, lh1Var2.computeSize());
            }
            int iE = iD + gl5.a.e(8, this.f396693m);
            mp2 mp2Var2 = this.f396694n;
            if (mp2Var2 != null) {
                iE += gl5.a.i(9, mp2Var2.computeSize());
            }
            int iG = iE + gl5.a.g(10, 8, linkedList2) + gl5.a.g(11, 8, linkedList) + gl5.a.e(12, this.f396697q);
            y71 y71Var2 = this.f396698r;
            if (y71Var2 != null) {
                iG += gl5.a.i(13, y71Var2.computeSize());
            }
            int iE2 = iG + gl5.a.e(14, this.f396699s);
            si2 si2Var2 = this.f396700t;
            if (si2Var2 != null) {
                iE2 += gl5.a.i(15, si2Var2.computeSize());
            }
            String str4 = this.f396701u;
            if (str4 != null) {
                iE2 += gl5.a.j(16, str4);
            }
            jg1 jg1Var2 = this.f396702v;
            if (jg1Var2 != null) {
                iE2 += gl5.a.i(17, jg1Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(18, this.f396703w) + gl5.a.h(19, this.f396704x) + gl5.a.g(20, 8, this.f396705y);
            i52 i52Var2 = this.f396706z;
            if (i52Var2 != null) {
                iE3 += gl5.a.i(21, i52Var2.computeSize());
            }
            a02 a02Var2 = this.A;
            if (a02Var2 != null) {
                iE3 += gl5.a.i(22, a02Var2.computeSize());
            }
            String str5 = this.B;
            if (str5 != null) {
                iE3 += gl5.a.j(23, str5);
            }
            String str6 = this.C;
            if (str6 != null) {
                iE3 += gl5.a.j(24, str6);
            }
            com.tencent.mm.protobuf.g gVar4 = this.D;
            if (gVar4 != null) {
                iE3 += gl5.a.b(25, gVar4);
            }
            return iE3 + gl5.a.e(26, this.E);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            this.f396705y.clear();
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
        cr2 cr2Var = (cr2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    cr2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr3 != null && bArr3.length > 0) {
                        rq0Var3.parseFrom(bArr3);
                    }
                    cr2Var.f396687d = rq0Var3;
                }
                return 0;
            case 3:
                cr2Var.f396688e = aVar3.d(iIntValue);
                return 0;
            case 4:
                cr2Var.f396689f = aVar3.f(iIntValue);
                return 0;
            case 5:
                cr2Var.f396690g = aVar3.f(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    is0 is0Var3 = new is0();
                    if (bArr4 != null && bArr4.length > 0) {
                        is0Var3.parseFrom(bArr4);
                    }
                    cr2Var.f396691h = is0Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    lh1 lh1Var3 = new lh1();
                    if (bArr5 != null && bArr5.length > 0) {
                        lh1Var3.parseFrom(bArr5);
                    }
                    cr2Var.f396692i = lh1Var3;
                }
                return 0;
            case 8:
                cr2Var.f396693m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    mp2 mp2Var3 = new mp2();
                    if (bArr6 != null && bArr6.length > 0) {
                        mp2Var3.parseFrom(bArr6);
                    }
                    cr2Var.f396694n = mp2Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    w74 w74Var = new w74();
                    if (bArr7 != null && bArr7.length > 0) {
                        w74Var.parseFrom(bArr7);
                    }
                    cr2Var.f396695o.add(w74Var);
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    js2 js2Var = new js2();
                    if (bArr8 != null && bArr8.length > 0) {
                        js2Var.parseFrom(bArr8);
                    }
                    cr2Var.f396696p.add(js2Var);
                }
                return 0;
            case 12:
                cr2Var.f396697q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    y71 y71Var3 = new y71();
                    if (bArr9 != null && bArr9.length > 0) {
                        y71Var3.parseFrom(bArr9);
                    }
                    cr2Var.f396698r = y71Var3;
                }
                return 0;
            case 14:
                cr2Var.f396699s = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    si2 si2Var3 = new si2();
                    if (bArr10 != null && bArr10.length > 0) {
                        si2Var3.parseFrom(bArr10);
                    }
                    cr2Var.f396700t = si2Var3;
                }
                return 0;
            case 16:
                cr2Var.f396701u = aVar3.k(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    jg1 jg1Var3 = new jg1();
                    if (bArr11 != null && bArr11.length > 0) {
                        jg1Var3.parseFrom(bArr11);
                    }
                    cr2Var.f396702v = jg1Var3;
                }
                return 0;
            case 18:
                cr2Var.f396703w = aVar3.g(iIntValue);
                return 0;
            case 19:
                cr2Var.f396704x = aVar3.i(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    m50 m50Var = new m50();
                    if (bArr12 != null && bArr12.length > 0) {
                        m50Var.parseFrom(bArr12);
                    }
                    cr2Var.f396705y.add(m50Var);
                }
                return 0;
            case 21:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    i52 i52Var3 = new i52();
                    if (bArr13 != null && bArr13.length > 0) {
                        i52Var3.parseFrom(bArr13);
                    }
                    cr2Var.f396706z = i52Var3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    a02 a02Var3 = new a02();
                    if (bArr14 != null && bArr14.length > 0) {
                        a02Var3.parseFrom(bArr14);
                    }
                    cr2Var.A = a02Var3;
                }
                return 0;
            case 23:
                cr2Var.B = aVar3.k(iIntValue);
                return 0;
            case 24:
                cr2Var.C = aVar3.k(iIntValue);
                return 0;
            case 25:
                cr2Var.D = aVar3.d(iIntValue);
                return 0;
            case 26:
                cr2Var.E = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
