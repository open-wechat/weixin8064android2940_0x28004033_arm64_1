package com.tencent.mm.plugin.luckymoney.model;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class x0 extends com.tencent.mm.protobuf.f {
    public double A;
    public m0 B;
    public String C;

    /* renamed from: d */
    public int f136956d;

    /* renamed from: e */
    public double f136957e;

    /* renamed from: f */
    public String f136958f;

    /* renamed from: g */
    public String f136959g;

    /* renamed from: h */
    public double f136960h;

    /* renamed from: i */
    public double f136961i;

    /* renamed from: m */
    public double f136962m;

    /* renamed from: n */
    public int f136963n;

    /* renamed from: o */
    public int f136964o;

    /* renamed from: p */
    public String f136965p;

    /* renamed from: q */
    public String f136966q;

    /* renamed from: r */
    public String f136967r;

    /* renamed from: s */
    public String f136968s;

    /* renamed from: t */
    public String f136969t;

    /* renamed from: u */
    public String f136970u;

    /* renamed from: v */
    public boolean f136971v;

    /* renamed from: w */
    public m0 f136972w;

    /* renamed from: x */
    public int f136973x;

    /* renamed from: y */
    public double f136974y;

    /* renamed from: z */
    public double f136975z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) fVar;
        return oy0.f.a(Integer.valueOf(this.f136956d), Integer.valueOf(x0Var.f136956d)) && oy0.f.a(Double.valueOf(this.f136957e), Double.valueOf(x0Var.f136957e)) && oy0.f.a(this.f136958f, x0Var.f136958f) && oy0.f.a(this.f136959g, x0Var.f136959g) && oy0.f.a(Double.valueOf(this.f136960h), Double.valueOf(x0Var.f136960h)) && oy0.f.a(Double.valueOf(this.f136961i), Double.valueOf(x0Var.f136961i)) && oy0.f.a(Double.valueOf(this.f136962m), Double.valueOf(x0Var.f136962m)) && oy0.f.a(Integer.valueOf(this.f136963n), Integer.valueOf(x0Var.f136963n)) && oy0.f.a(Integer.valueOf(this.f136964o), Integer.valueOf(x0Var.f136964o)) && oy0.f.a(this.f136965p, x0Var.f136965p) && oy0.f.a(this.f136966q, x0Var.f136966q) && oy0.f.a(this.f136967r, x0Var.f136967r) && oy0.f.a(this.f136968s, x0Var.f136968s) && oy0.f.a(this.f136969t, x0Var.f136969t) && oy0.f.a(this.f136970u, x0Var.f136970u) && oy0.f.a(Boolean.valueOf(this.f136971v), Boolean.valueOf(x0Var.f136971v)) && oy0.f.a(this.f136972w, x0Var.f136972w) && oy0.f.a(Integer.valueOf(this.f136973x), Integer.valueOf(x0Var.f136973x)) && oy0.f.a(Double.valueOf(this.f136974y), Double.valueOf(x0Var.f136974y)) && oy0.f.a(Double.valueOf(this.f136975z), Double.valueOf(x0Var.f136975z)) && oy0.f.a(Double.valueOf(this.A), Double.valueOf(x0Var.A)) && oy0.f.a(this.B, x0Var.B) && oy0.f.a(this.C, x0Var.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f136956d);
            aVar.c(2, this.f136957e);
            String str = this.f136958f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f136959g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.c(5, this.f136960h);
            aVar.c(6, this.f136961i);
            aVar.c(7, this.f136962m);
            aVar.e(8, this.f136963n);
            aVar.e(9, this.f136964o);
            String str3 = this.f136965p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            String str4 = this.f136966q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f136967r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f136968s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f136969t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            String str8 = this.f136970u;
            if (str8 != null) {
                aVar.j(15, str8);
            }
            aVar.a(16, this.f136971v);
            m0 m0Var = this.f136972w;
            if (m0Var != null) {
                aVar.i(17, m0Var.computeSize());
                this.f136972w.writeFields(aVar);
            }
            aVar.e(18, this.f136973x);
            aVar.c(19, this.f136974y);
            aVar.c(20, this.f136975z);
            aVar.c(21, this.A);
            m0 m0Var2 = this.B;
            if (m0Var2 != null) {
                aVar.i(22, m0Var2.computeSize());
                this.B.writeFields(aVar);
            }
            String str9 = this.C;
            if (str9 != null) {
                aVar.j(23, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f136956d) + 0 + gl5.a.c(2, this.f136957e);
            String str10 = this.f136958f;
            if (str10 != null) {
                iE += gl5.a.j(3, str10);
            }
            String str11 = this.f136959g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            int iC = iE + gl5.a.c(5, this.f136960h) + gl5.a.c(6, this.f136961i) + gl5.a.c(7, this.f136962m) + gl5.a.e(8, this.f136963n) + gl5.a.e(9, this.f136964o);
            String str12 = this.f136965p;
            if (str12 != null) {
                iC += gl5.a.j(10, str12);
            }
            String str13 = this.f136966q;
            if (str13 != null) {
                iC += gl5.a.j(11, str13);
            }
            String str14 = this.f136967r;
            if (str14 != null) {
                iC += gl5.a.j(12, str14);
            }
            String str15 = this.f136968s;
            if (str15 != null) {
                iC += gl5.a.j(13, str15);
            }
            String str16 = this.f136969t;
            if (str16 != null) {
                iC += gl5.a.j(14, str16);
            }
            String str17 = this.f136970u;
            if (str17 != null) {
                iC += gl5.a.j(15, str17);
            }
            int iA = iC + gl5.a.a(16, this.f136971v);
            m0 m0Var3 = this.f136972w;
            if (m0Var3 != null) {
                iA += gl5.a.i(17, m0Var3.computeSize());
            }
            int iE2 = iA + gl5.a.e(18, this.f136973x) + gl5.a.c(19, this.f136974y) + gl5.a.c(20, this.f136975z) + gl5.a.c(21, this.A);
            m0 m0Var4 = this.B;
            if (m0Var4 != null) {
                iE2 += gl5.a.i(22, m0Var4.computeSize());
            }
            String str18 = this.C;
            return str18 != null ? iE2 + gl5.a.j(23, str18) : iE2;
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
        x0 x0Var = (x0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x0Var.f136956d = aVar3.g(iIntValue);
                return 0;
            case 2:
                x0Var.f136957e = aVar3.e(iIntValue);
                return 0;
            case 3:
                x0Var.f136958f = aVar3.k(iIntValue);
                return 0;
            case 4:
                x0Var.f136959g = aVar3.k(iIntValue);
                return 0;
            case 5:
                x0Var.f136960h = aVar3.e(iIntValue);
                return 0;
            case 6:
                x0Var.f136961i = aVar3.e(iIntValue);
                return 0;
            case 7:
                x0Var.f136962m = aVar3.e(iIntValue);
                return 0;
            case 8:
                x0Var.f136963n = aVar3.g(iIntValue);
                return 0;
            case 9:
                x0Var.f136964o = aVar3.g(iIntValue);
                return 0;
            case 10:
                x0Var.f136965p = aVar3.k(iIntValue);
                return 0;
            case 11:
                x0Var.f136966q = aVar3.k(iIntValue);
                return 0;
            case 12:
                x0Var.f136967r = aVar3.k(iIntValue);
                return 0;
            case 13:
                x0Var.f136968s = aVar3.k(iIntValue);
                return 0;
            case 14:
                x0Var.f136969t = aVar3.k(iIntValue);
                return 0;
            case 15:
                x0Var.f136970u = aVar3.k(iIntValue);
                return 0;
            case 16:
                x0Var.f136971v = aVar3.c(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    m0 m0Var5 = new m0();
                    if (bArr != null && bArr.length > 0) {
                        m0Var5.parseFrom(bArr);
                    }
                    x0Var.f136972w = m0Var5;
                }
                return 0;
            case 18:
                x0Var.f136973x = aVar3.g(iIntValue);
                return 0;
            case 19:
                x0Var.f136974y = aVar3.e(iIntValue);
                return 0;
            case 20:
                x0Var.f136975z = aVar3.e(iIntValue);
                return 0;
            case 21:
                x0Var.A = aVar3.e(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    m0 m0Var6 = new m0();
                    if (bArr2 != null && bArr2.length > 0) {
                        m0Var6.parseFrom(bArr2);
                    }
                    x0Var.B = m0Var6;
                }
                return 0;
            case 23:
                x0Var.C = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
