package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p54 extends com.tencent.mm.protobuf.f {
    public String A;
    public final LinkedList B = new LinkedList();
    public long C;
    public long D;
    public long E;
    public w54 F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f407105J;
    public long K;
    public boolean L;

    /* renamed from: d */
    public String f407106d;

    /* renamed from: e */
    public String f407107e;

    /* renamed from: f */
    public String f407108f;

    /* renamed from: g */
    public String f407109g;

    /* renamed from: h */
    public String f407110h;

    /* renamed from: i */
    public String f407111i;

    /* renamed from: m */
    public String f407112m;

    /* renamed from: n */
    public String f407113n;

    /* renamed from: o */
    public String f407114o;

    /* renamed from: p */
    public String f407115p;

    /* renamed from: q */
    public String f407116q;

    /* renamed from: r */
    public long f407117r;

    /* renamed from: s */
    public String f407118s;

    /* renamed from: t */
    public String f407119t;

    /* renamed from: u */
    public int f407120u;

    /* renamed from: v */
    public String f407121v;

    /* renamed from: w */
    public String f407122w;

    /* renamed from: x */
    public boolean f407123x;

    /* renamed from: y */
    public boolean f407124y;

    /* renamed from: z */
    public String f407125z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p54)) {
            return false;
        }
        p54 p54Var = (p54) fVar;
        return oy0.f.a(this.f407106d, p54Var.f407106d) && oy0.f.a(this.f407107e, p54Var.f407107e) && oy0.f.a(this.f407108f, p54Var.f407108f) && oy0.f.a(this.f407109g, p54Var.f407109g) && oy0.f.a(this.f407110h, p54Var.f407110h) && oy0.f.a(this.f407111i, p54Var.f407111i) && oy0.f.a(this.f407112m, p54Var.f407112m) && oy0.f.a(this.f407113n, p54Var.f407113n) && oy0.f.a(this.f407114o, p54Var.f407114o) && oy0.f.a(this.f407115p, p54Var.f407115p) && oy0.f.a(this.f407116q, p54Var.f407116q) && oy0.f.a(Long.valueOf(this.f407117r), Long.valueOf(p54Var.f407117r)) && oy0.f.a(this.f407118s, p54Var.f407118s) && oy0.f.a(this.f407119t, p54Var.f407119t) && oy0.f.a(Integer.valueOf(this.f407120u), Integer.valueOf(p54Var.f407120u)) && oy0.f.a(this.f407121v, p54Var.f407121v) && oy0.f.a(this.f407122w, p54Var.f407122w) && oy0.f.a(Boolean.valueOf(this.f407123x), Boolean.valueOf(p54Var.f407123x)) && oy0.f.a(Boolean.valueOf(this.f407124y), Boolean.valueOf(p54Var.f407124y)) && oy0.f.a(this.f407125z, p54Var.f407125z) && oy0.f.a(this.A, p54Var.A) && oy0.f.a(this.B, p54Var.B) && oy0.f.a(Long.valueOf(this.C), Long.valueOf(p54Var.C)) && oy0.f.a(Long.valueOf(this.D), Long.valueOf(p54Var.D)) && oy0.f.a(Long.valueOf(this.E), Long.valueOf(p54Var.E)) && oy0.f.a(this.F, p54Var.F) && oy0.f.a(this.G, p54Var.G) && oy0.f.a(this.H, p54Var.H) && oy0.f.a(this.I, p54Var.I) && oy0.f.a(this.f407105J, p54Var.f407105J) && oy0.f.a(Long.valueOf(this.K), Long.valueOf(p54Var.K)) && oy0.f.a(Boolean.valueOf(this.L), Boolean.valueOf(p54Var.L));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.B;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407106d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407107e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407108f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407109g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f407110h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f407111i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f407112m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f407113n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f407114o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            String str10 = this.f407115p;
            if (str10 != null) {
                aVar.j(10, str10);
            }
            String str11 = this.f407116q;
            if (str11 != null) {
                aVar.j(11, str11);
            }
            aVar.h(12, this.f407117r);
            String str12 = this.f407118s;
            if (str12 != null) {
                aVar.j(13, str12);
            }
            String str13 = this.f407119t;
            if (str13 != null) {
                aVar.j(14, str13);
            }
            aVar.e(15, this.f407120u);
            String str14 = this.f407121v;
            if (str14 != null) {
                aVar.j(16, str14);
            }
            String str15 = this.f407122w;
            if (str15 != null) {
                aVar.j(17, str15);
            }
            aVar.a(18, this.f407123x);
            aVar.a(19, this.f407124y);
            String str16 = this.f407125z;
            if (str16 != null) {
                aVar.j(20, str16);
            }
            String str17 = this.A;
            if (str17 != null) {
                aVar.j(21, str17);
            }
            aVar.g(22, 8, linkedList);
            aVar.h(23, this.C);
            aVar.h(26, this.D);
            aVar.h(29, this.E);
            w54 w54Var = this.F;
            if (w54Var != null) {
                aVar.i(30, w54Var.computeSize());
                this.F.writeFields(aVar);
            }
            String str18 = this.G;
            if (str18 != null) {
                aVar.j(31, str18);
            }
            String str19 = this.H;
            if (str19 != null) {
                aVar.j(32, str19);
            }
            String str20 = this.I;
            if (str20 != null) {
                aVar.j(40, str20);
            }
            String str21 = this.f407105J;
            if (str21 != null) {
                aVar.j(42, str21);
            }
            aVar.h(45, this.K);
            aVar.a(52, this.L);
            return 0;
        }
        if (i16 == 1) {
            String str22 = this.f407106d;
            int iJ = str22 != null ? gl5.a.j(1, str22) + 0 : 0;
            String str23 = this.f407107e;
            if (str23 != null) {
                iJ += gl5.a.j(2, str23);
            }
            String str24 = this.f407108f;
            if (str24 != null) {
                iJ += gl5.a.j(3, str24);
            }
            String str25 = this.f407109g;
            if (str25 != null) {
                iJ += gl5.a.j(4, str25);
            }
            String str26 = this.f407110h;
            if (str26 != null) {
                iJ += gl5.a.j(5, str26);
            }
            String str27 = this.f407111i;
            if (str27 != null) {
                iJ += gl5.a.j(6, str27);
            }
            String str28 = this.f407112m;
            if (str28 != null) {
                iJ += gl5.a.j(7, str28);
            }
            String str29 = this.f407113n;
            if (str29 != null) {
                iJ += gl5.a.j(8, str29);
            }
            String str30 = this.f407114o;
            if (str30 != null) {
                iJ += gl5.a.j(9, str30);
            }
            String str31 = this.f407115p;
            if (str31 != null) {
                iJ += gl5.a.j(10, str31);
            }
            String str32 = this.f407116q;
            if (str32 != null) {
                iJ += gl5.a.j(11, str32);
            }
            int iH = iJ + gl5.a.h(12, this.f407117r);
            String str33 = this.f407118s;
            if (str33 != null) {
                iH += gl5.a.j(13, str33);
            }
            String str34 = this.f407119t;
            if (str34 != null) {
                iH += gl5.a.j(14, str34);
            }
            int iE = iH + gl5.a.e(15, this.f407120u);
            String str35 = this.f407121v;
            if (str35 != null) {
                iE += gl5.a.j(16, str35);
            }
            String str36 = this.f407122w;
            if (str36 != null) {
                iE += gl5.a.j(17, str36);
            }
            int iA = iE + gl5.a.a(18, this.f407123x) + gl5.a.a(19, this.f407124y);
            String str37 = this.f407125z;
            if (str37 != null) {
                iA += gl5.a.j(20, str37);
            }
            String str38 = this.A;
            if (str38 != null) {
                iA += gl5.a.j(21, str38);
            }
            int iG = iA + gl5.a.g(22, 8, linkedList) + gl5.a.h(23, this.C) + gl5.a.h(26, this.D) + gl5.a.h(29, this.E);
            w54 w54Var2 = this.F;
            if (w54Var2 != null) {
                iG += gl5.a.i(30, w54Var2.computeSize());
            }
            String str39 = this.G;
            if (str39 != null) {
                iG += gl5.a.j(31, str39);
            }
            String str40 = this.H;
            if (str40 != null) {
                iG += gl5.a.j(32, str40);
            }
            String str41 = this.I;
            if (str41 != null) {
                iG += gl5.a.j(40, str41);
            }
            String str42 = this.f407105J;
            if (str42 != null) {
                iG += gl5.a.j(42, str42);
            }
            return iG + gl5.a.h(45, this.K) + gl5.a.a(52, this.L);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        p54 p54Var = (p54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 26) {
            p54Var.D = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 40) {
            p54Var.I = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 42) {
            p54Var.f407105J = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 45) {
            p54Var.K = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 52) {
            p54Var.L = aVar3.c(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                p54Var.f407106d = aVar3.k(iIntValue);
                return 0;
            case 2:
                p54Var.f407107e = aVar3.k(iIntValue);
                return 0;
            case 3:
                p54Var.f407108f = aVar3.k(iIntValue);
                return 0;
            case 4:
                p54Var.f407109g = aVar3.k(iIntValue);
                return 0;
            case 5:
                p54Var.f407110h = aVar3.k(iIntValue);
                return 0;
            case 6:
                p54Var.f407111i = aVar3.k(iIntValue);
                return 0;
            case 7:
                p54Var.f407112m = aVar3.k(iIntValue);
                return 0;
            case 8:
                p54Var.f407113n = aVar3.k(iIntValue);
                return 0;
            case 9:
                p54Var.f407114o = aVar3.k(iIntValue);
                return 0;
            case 10:
                p54Var.f407115p = aVar3.k(iIntValue);
                return 0;
            case 11:
                p54Var.f407116q = aVar3.k(iIntValue);
                return 0;
            case 12:
                p54Var.f407117r = aVar3.i(iIntValue);
                return 0;
            case 13:
                p54Var.f407118s = aVar3.k(iIntValue);
                return 0;
            case 14:
                p54Var.f407119t = aVar3.k(iIntValue);
                return 0;
            case 15:
                p54Var.f407120u = aVar3.g(iIntValue);
                return 0;
            case 16:
                p54Var.f407121v = aVar3.k(iIntValue);
                return 0;
            case 17:
                p54Var.f407122w = aVar3.k(iIntValue);
                return 0;
            case 18:
                p54Var.f407123x = aVar3.c(iIntValue);
                return 0;
            case 19:
                p54Var.f407124y = aVar3.c(iIntValue);
                return 0;
            case 20:
                p54Var.f407125z = aVar3.k(iIntValue);
                return 0;
            case 21:
                p54Var.A = aVar3.k(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    v54 v54Var = new v54();
                    if (bArr2 != null && bArr2.length > 0) {
                        v54Var.parseFrom(bArr2);
                    }
                    p54Var.B.add(v54Var);
                }
                return 0;
            case 23:
                p54Var.C = aVar3.i(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 29:
                        p54Var.E = aVar3.i(iIntValue);
                        return 0;
                    case 30:
                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                        int size2 = linkedListJ2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                            w54 w54Var3 = new w54();
                            if (bArr3 != null && bArr3.length > 0) {
                                w54Var3.parseFrom(bArr3);
                            }
                            p54Var.F = w54Var3;
                        }
                        return 0;
                    case 31:
                        p54Var.G = aVar3.k(iIntValue);
                        return 0;
                    case 32:
                        p54Var.H = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
