package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v0 extends com.tencent.mm.protobuf.f {
    public static final v0 L = new v0();

    /* renamed from: d */
    public long f203561d = 0;

    /* renamed from: e */
    public y0 f203562e = y0.f203646f;

    /* renamed from: f */
    public String f203563f = "";

    /* renamed from: g */
    public long f203564g = 0;

    /* renamed from: h */
    public long f203565h = 0;

    /* renamed from: i */
    public int f203566i = 0;

    /* renamed from: m */
    public int f203567m = 0;

    /* renamed from: n */
    public boolean f203568n = false;

    /* renamed from: o */
    public boolean f203569o = false;

    /* renamed from: p */
    public boolean f203570p = false;

    /* renamed from: q */
    public boolean f203571q = false;

    /* renamed from: r */
    public String f203572r = "";

    /* renamed from: s */
    public String f203573s = "";

    /* renamed from: t */
    public String f203574t = "";

    /* renamed from: u */
    public int f203575u = 0;

    /* renamed from: v */
    public String f203576v = "";

    /* renamed from: w */
    public String f203577w = "";

    /* renamed from: x */
    public long f203578x = 0;

    /* renamed from: y */
    public int f203579y = 0;

    /* renamed from: z */
    public int f203580z = 0;
    public com.tencent.mm.protobuf.g A = com.tencent.mm.protobuf.g.f181695b;
    public long B = 0;
    public int C = 0;
    public int D = 0;
    public String E = "";
    public int F = 0;
    public boolean G = false;
    public String H = "";
    public final LinkedList I = new LinkedList();

    /* renamed from: J */
    public int f203560J = 0;
    public boolean K = false;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public v0 parseFrom(byte[] bArr) {
        return (v0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) fVar;
        return oy0.f.a(Long.valueOf(this.f203561d), Long.valueOf(v0Var.f203561d)) && oy0.f.a(this.f203562e, v0Var.f203562e) && oy0.f.a(this.f203563f, v0Var.f203563f) && oy0.f.a(Long.valueOf(this.f203564g), Long.valueOf(v0Var.f203564g)) && oy0.f.a(Long.valueOf(this.f203565h), Long.valueOf(v0Var.f203565h)) && oy0.f.a(Integer.valueOf(this.f203566i), Integer.valueOf(v0Var.f203566i)) && oy0.f.a(Integer.valueOf(this.f203567m), Integer.valueOf(v0Var.f203567m)) && oy0.f.a(Boolean.valueOf(this.f203568n), Boolean.valueOf(v0Var.f203568n)) && oy0.f.a(Boolean.valueOf(this.f203569o), Boolean.valueOf(v0Var.f203569o)) && oy0.f.a(Boolean.valueOf(this.f203570p), Boolean.valueOf(v0Var.f203570p)) && oy0.f.a(Boolean.valueOf(this.f203571q), Boolean.valueOf(v0Var.f203571q)) && oy0.f.a(this.f203572r, v0Var.f203572r) && oy0.f.a(this.f203573s, v0Var.f203573s) && oy0.f.a(this.f203574t, v0Var.f203574t) && oy0.f.a(Integer.valueOf(this.f203575u), Integer.valueOf(v0Var.f203575u)) && oy0.f.a(this.f203576v, v0Var.f203576v) && oy0.f.a(this.f203577w, v0Var.f203577w) && oy0.f.a(Long.valueOf(this.f203578x), Long.valueOf(v0Var.f203578x)) && oy0.f.a(Integer.valueOf(this.f203579y), Integer.valueOf(v0Var.f203579y)) && oy0.f.a(Integer.valueOf(this.f203580z), Integer.valueOf(v0Var.f203580z)) && oy0.f.a(this.A, v0Var.A) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(v0Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(v0Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(v0Var.D)) && oy0.f.a(this.E, v0Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(v0Var.F)) && oy0.f.a(Boolean.valueOf(this.G), Boolean.valueOf(v0Var.G)) && oy0.f.a(this.H, v0Var.H) && oy0.f.a(this.I, v0Var.I) && oy0.f.a(Integer.valueOf(this.f203560J), Integer.valueOf(v0Var.f203560J)) && oy0.f.a(Boolean.valueOf(this.K), Boolean.valueOf(v0Var.K));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.I;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203561d);
            y0 y0Var = this.f203562e;
            if (y0Var != null) {
                aVar.i(2, y0Var.computeSize());
                this.f203562e.writeFields(aVar);
            }
            String str = this.f203563f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f203564g);
            aVar.h(5, this.f203565h);
            aVar.e(6, this.f203566i);
            aVar.e(7, this.f203567m);
            aVar.a(8, this.f203568n);
            aVar.a(9, this.f203569o);
            aVar.a(10, this.f203570p);
            aVar.a(11, this.f203571q);
            String str2 = this.f203572r;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            String str3 = this.f203573s;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            String str4 = this.f203574t;
            if (str4 != null) {
                aVar.j(14, str4);
            }
            aVar.e(15, this.f203575u);
            String str5 = this.f203576v;
            if (str5 != null) {
                aVar.j(16, str5);
            }
            String str6 = this.f203577w;
            if (str6 != null) {
                aVar.j(17, str6);
            }
            aVar.h(18, this.f203578x);
            aVar.e(19, this.f203579y);
            aVar.e(20, this.f203580z);
            com.tencent.mm.protobuf.g gVar = this.A;
            if (gVar != null) {
                aVar.b(21, gVar);
            }
            aVar.h(22, this.B);
            aVar.e(23, this.C);
            aVar.e(24, this.D);
            String str7 = this.E;
            if (str7 != null) {
                aVar.j(25, str7);
            }
            aVar.e(26, this.F);
            aVar.a(27, this.G);
            String str8 = this.H;
            if (str8 != null) {
                aVar.j(28, str8);
            }
            aVar.g(29, 8, linkedList);
            aVar.e(30, this.f203560J);
            aVar.a(31, this.K);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f203561d) + 0;
            y0 y0Var2 = this.f203562e;
            if (y0Var2 != null) {
                iH += gl5.a.i(2, y0Var2.computeSize());
            }
            String str9 = this.f203563f;
            if (str9 != null) {
                iH += gl5.a.j(3, str9);
            }
            int iH2 = iH + gl5.a.h(4, this.f203564g) + gl5.a.h(5, this.f203565h) + gl5.a.e(6, this.f203566i) + gl5.a.e(7, this.f203567m) + gl5.a.a(8, this.f203568n) + gl5.a.a(9, this.f203569o) + gl5.a.a(10, this.f203570p) + gl5.a.a(11, this.f203571q);
            String str10 = this.f203572r;
            if (str10 != null) {
                iH2 += gl5.a.j(12, str10);
            }
            String str11 = this.f203573s;
            if (str11 != null) {
                iH2 += gl5.a.j(13, str11);
            }
            String str12 = this.f203574t;
            if (str12 != null) {
                iH2 += gl5.a.j(14, str12);
            }
            int iE = iH2 + gl5.a.e(15, this.f203575u);
            String str13 = this.f203576v;
            if (str13 != null) {
                iE += gl5.a.j(16, str13);
            }
            String str14 = this.f203577w;
            if (str14 != null) {
                iE += gl5.a.j(17, str14);
            }
            int iH3 = iE + gl5.a.h(18, this.f203578x) + gl5.a.e(19, this.f203579y) + gl5.a.e(20, this.f203580z);
            com.tencent.mm.protobuf.g gVar2 = this.A;
            if (gVar2 != null) {
                iH3 += gl5.a.b(21, gVar2);
            }
            int iH4 = iH3 + gl5.a.h(22, this.B) + gl5.a.e(23, this.C) + gl5.a.e(24, this.D);
            String str15 = this.E;
            if (str15 != null) {
                iH4 += gl5.a.j(25, str15);
            }
            int iE2 = iH4 + gl5.a.e(26, this.F) + gl5.a.a(27, this.G);
            String str16 = this.H;
            if (str16 != null) {
                iE2 += gl5.a.j(28, str16);
            }
            return iE2 + gl5.a.g(29, 8, linkedList) + gl5.a.e(30, this.f203560J) + gl5.a.a(31, this.K);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f203561d = aVar3.i(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    y0 y0Var3 = new y0();
                    if (bArr != null && bArr.length > 0) {
                        y0Var3.parseFrom(bArr);
                    }
                    this.f203562e = y0Var3;
                }
                return 0;
            case 3:
                this.f203563f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203564g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f203565h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f203566i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203567m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203568n = aVar3.c(iIntValue);
                return 0;
            case 9:
                this.f203569o = aVar3.c(iIntValue);
                return 0;
            case 10:
                this.f203570p = aVar3.c(iIntValue);
                return 0;
            case 11:
                this.f203571q = aVar3.c(iIntValue);
                return 0;
            case 12:
                this.f203572r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f203573s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203574t = aVar3.k(iIntValue);
                return 0;
            case 15:
                this.f203575u = aVar3.g(iIntValue);
                return 0;
            case 16:
                this.f203576v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f203577w = aVar3.k(iIntValue);
                return 0;
            case 18:
                this.f203578x = aVar3.i(iIntValue);
                return 0;
            case 19:
                this.f203579y = aVar3.g(iIntValue);
                return 0;
            case 20:
                this.f203580z = aVar3.g(iIntValue);
                return 0;
            case 21:
                this.A = aVar3.d(iIntValue);
                return 0;
            case 22:
                this.B = aVar3.i(iIntValue);
                return 0;
            case 23:
                this.C = aVar3.g(iIntValue);
                return 0;
            case 24:
                this.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                this.E = aVar3.k(iIntValue);
                return 0;
            case 26:
                this.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                this.G = aVar3.c(iIntValue);
                return 0;
            case 28:
                this.H = aVar3.k(iIntValue);
                return 0;
            case 29:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    b2 b2Var = new b2();
                    if (bArr2 != null && bArr2.length > 0) {
                        b2Var.parseFrom(bArr2);
                    }
                    linkedList.add(b2Var);
                }
                return 0;
            case 30:
                this.f203560J = aVar3.g(iIntValue);
                return 0;
            case 31:
                this.K = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
