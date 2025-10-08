package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class kv3 extends df5 {
    public iv3 A;
    public boolean B;
    public boolean C;

    /* renamed from: d */
    public String f403481d;

    /* renamed from: e */
    public wz6 f403482e;

    /* renamed from: f */
    public int f403483f;

    /* renamed from: g */
    public i27 f403484g;

    /* renamed from: h */
    public b17 f403485h;

    /* renamed from: i */
    public q37 f403486i;

    /* renamed from: m */
    public y17 f403487m;

    /* renamed from: n */
    public j27 f403488n;

    /* renamed from: o */
    public int f403489o;

    /* renamed from: p */
    public String f403490p;

    /* renamed from: q */
    public String f403491q;

    /* renamed from: r */
    public boolean f403492r;

    /* renamed from: s */
    public boolean f403493s;

    /* renamed from: t */
    public k27 f403494t;

    /* renamed from: u */
    public mi4 f403495u;

    /* renamed from: v */
    public String f403496v;

    /* renamed from: w */
    public u20 f403497w;

    /* renamed from: x */
    public c27 f403498x;

    /* renamed from: y */
    public int f403499y;

    /* renamed from: z */
    public String f403500z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kv3)) {
            return false;
        }
        kv3 kv3Var = (kv3) fVar;
        return oy0.f.a(this.BaseRequest, kv3Var.BaseRequest) && oy0.f.a(this.f403481d, kv3Var.f403481d) && oy0.f.a(this.f403482e, kv3Var.f403482e) && oy0.f.a(Integer.valueOf(this.f403483f), Integer.valueOf(kv3Var.f403483f)) && oy0.f.a(this.f403484g, kv3Var.f403484g) && oy0.f.a(this.f403485h, kv3Var.f403485h) && oy0.f.a(this.f403486i, kv3Var.f403486i) && oy0.f.a(this.f403487m, kv3Var.f403487m) && oy0.f.a(this.f403488n, kv3Var.f403488n) && oy0.f.a(Integer.valueOf(this.f403489o), Integer.valueOf(kv3Var.f403489o)) && oy0.f.a(this.f403490p, kv3Var.f403490p) && oy0.f.a(this.f403491q, kv3Var.f403491q) && oy0.f.a(Boolean.valueOf(this.f403492r), Boolean.valueOf(kv3Var.f403492r)) && oy0.f.a(Boolean.valueOf(this.f403493s), Boolean.valueOf(kv3Var.f403493s)) && oy0.f.a(this.f403494t, kv3Var.f403494t) && oy0.f.a(this.f403495u, kv3Var.f403495u) && oy0.f.a(this.f403496v, kv3Var.f403496v) && oy0.f.a(this.f403497w, kv3Var.f403497w) && oy0.f.a(this.f403498x, kv3Var.f403498x) && oy0.f.a(Integer.valueOf(this.f403499y), Integer.valueOf(kv3Var.f403499y)) && oy0.f.a(this.f403500z, kv3Var.f403500z) && oy0.f.a(this.A, kv3Var.A) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(kv3Var.B)) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(kv3Var.C));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f403481d;
            if (str != null) {
                aVar.j(2, str);
            }
            wz6 wz6Var = this.f403482e;
            if (wz6Var != null) {
                aVar.i(3, wz6Var.computeSize());
                this.f403482e.writeFields(aVar);
            }
            aVar.e(4, this.f403483f);
            i27 i27Var = this.f403484g;
            if (i27Var != null) {
                aVar.i(5, i27Var.computeSize());
                this.f403484g.writeFields(aVar);
            }
            b17 b17Var = this.f403485h;
            if (b17Var != null) {
                aVar.i(6, b17Var.computeSize());
                this.f403485h.writeFields(aVar);
            }
            q37 q37Var = this.f403486i;
            if (q37Var != null) {
                aVar.i(7, q37Var.computeSize());
                this.f403486i.writeFields(aVar);
            }
            y17 y17Var = this.f403487m;
            if (y17Var != null) {
                aVar.i(8, y17Var.computeSize());
                this.f403487m.writeFields(aVar);
            }
            j27 j27Var = this.f403488n;
            if (j27Var != null) {
                aVar.i(9, j27Var.computeSize());
                this.f403488n.writeFields(aVar);
            }
            aVar.e(10, this.f403489o);
            String str2 = this.f403490p;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            String str3 = this.f403491q;
            if (str3 != null) {
                aVar.j(12, str3);
            }
            aVar.a(13, this.f403492r);
            aVar.a(14, this.f403493s);
            k27 k27Var = this.f403494t;
            if (k27Var != null) {
                aVar.i(15, k27Var.computeSize());
                this.f403494t.writeFields(aVar);
            }
            mi4 mi4Var = this.f403495u;
            if (mi4Var != null) {
                aVar.i(16, mi4Var.computeSize());
                this.f403495u.writeFields(aVar);
            }
            String str4 = this.f403496v;
            if (str4 != null) {
                aVar.j(17, str4);
            }
            u20 u20Var = this.f403497w;
            if (u20Var != null) {
                aVar.i(18, u20Var.computeSize());
                this.f403497w.writeFields(aVar);
            }
            c27 c27Var = this.f403498x;
            if (c27Var != null) {
                aVar.i(19, c27Var.computeSize());
                this.f403498x.writeFields(aVar);
            }
            aVar.e(20, this.f403499y);
            String str5 = this.f403500z;
            if (str5 != null) {
                aVar.j(22, str5);
            }
            iv3 iv3Var = this.A;
            if (iv3Var != null) {
                aVar.i(23, iv3Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.a(24, this.B);
            aVar.a(25, this.C);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str6 = this.f403481d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            wz6 wz6Var2 = this.f403482e;
            if (wz6Var2 != null) {
                i17 += gl5.a.i(3, wz6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f403483f);
            i27 i27Var2 = this.f403484g;
            if (i27Var2 != null) {
                iE += gl5.a.i(5, i27Var2.computeSize());
            }
            b17 b17Var2 = this.f403485h;
            if (b17Var2 != null) {
                iE += gl5.a.i(6, b17Var2.computeSize());
            }
            q37 q37Var2 = this.f403486i;
            if (q37Var2 != null) {
                iE += gl5.a.i(7, q37Var2.computeSize());
            }
            y17 y17Var2 = this.f403487m;
            if (y17Var2 != null) {
                iE += gl5.a.i(8, y17Var2.computeSize());
            }
            j27 j27Var2 = this.f403488n;
            if (j27Var2 != null) {
                iE += gl5.a.i(9, j27Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(10, this.f403489o);
            String str7 = this.f403490p;
            if (str7 != null) {
                iE2 += gl5.a.j(11, str7);
            }
            String str8 = this.f403491q;
            if (str8 != null) {
                iE2 += gl5.a.j(12, str8);
            }
            int iA = iE2 + gl5.a.a(13, this.f403492r) + gl5.a.a(14, this.f403493s);
            k27 k27Var2 = this.f403494t;
            if (k27Var2 != null) {
                iA += gl5.a.i(15, k27Var2.computeSize());
            }
            mi4 mi4Var2 = this.f403495u;
            if (mi4Var2 != null) {
                iA += gl5.a.i(16, mi4Var2.computeSize());
            }
            String str9 = this.f403496v;
            if (str9 != null) {
                iA += gl5.a.j(17, str9);
            }
            u20 u20Var2 = this.f403497w;
            if (u20Var2 != null) {
                iA += gl5.a.i(18, u20Var2.computeSize());
            }
            c27 c27Var2 = this.f403498x;
            if (c27Var2 != null) {
                iA += gl5.a.i(19, c27Var2.computeSize());
            }
            int iE3 = iA + gl5.a.e(20, this.f403499y);
            String str10 = this.f403500z;
            if (str10 != null) {
                iE3 += gl5.a.j(22, str10);
            }
            iv3 iv3Var2 = this.A;
            if (iv3Var2 != null) {
                iE3 += gl5.a.i(23, iv3Var2.computeSize());
            }
            return iE3 + gl5.a.a(24, this.B) + gl5.a.a(25, this.C);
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
        kv3 kv3Var = (kv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    kv3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                kv3Var.f403481d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    wz6 wz6Var3 = new wz6();
                    if (bArr2 != null && bArr2.length > 0) {
                        wz6Var3.parseFrom(bArr2);
                    }
                    kv3Var.f403482e = wz6Var3;
                }
                return 0;
            case 4:
                kv3Var.f403483f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    i27 i27Var3 = new i27();
                    if (bArr3 != null && bArr3.length > 0) {
                        i27Var3.parseFrom(bArr3);
                    }
                    kv3Var.f403484g = i27Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    b17 b17Var3 = new b17();
                    if (bArr4 != null && bArr4.length > 0) {
                        b17Var3.parseFrom(bArr4);
                    }
                    kv3Var.f403485h = b17Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    q37 q37Var3 = new q37();
                    if (bArr5 != null && bArr5.length > 0) {
                        q37Var3.parseFrom(bArr5);
                    }
                    kv3Var.f403486i = q37Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    y17 y17Var3 = new y17();
                    if (bArr6 != null && bArr6.length > 0) {
                        y17Var3.parseFrom(bArr6);
                    }
                    kv3Var.f403487m = y17Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    j27 j27Var3 = new j27();
                    if (bArr7 != null && bArr7.length > 0) {
                        j27Var3.parseFrom(bArr7);
                    }
                    kv3Var.f403488n = j27Var3;
                }
                return 0;
            case 10:
                kv3Var.f403489o = aVar3.g(iIntValue);
                return 0;
            case 11:
                kv3Var.f403490p = aVar3.k(iIntValue);
                return 0;
            case 12:
                kv3Var.f403491q = aVar3.k(iIntValue);
                return 0;
            case 13:
                kv3Var.f403492r = aVar3.c(iIntValue);
                return 0;
            case 14:
                kv3Var.f403493s = aVar3.c(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    k27 k27Var3 = new k27();
                    if (bArr8 != null && bArr8.length > 0) {
                        k27Var3.parseFrom(bArr8);
                    }
                    kv3Var.f403494t = k27Var3;
                }
                return 0;
            case 16:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    mi4 mi4Var3 = new mi4();
                    if (bArr9 != null && bArr9.length > 0) {
                        mi4Var3.parseFrom(bArr9);
                    }
                    kv3Var.f403495u = mi4Var3;
                }
                return 0;
            case 17:
                kv3Var.f403496v = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    u20 u20Var3 = new u20();
                    if (bArr10 != null && bArr10.length > 0) {
                        u20Var3.parseFrom(bArr10);
                    }
                    kv3Var.f403497w = u20Var3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    c27 c27Var3 = new c27();
                    if (bArr11 != null && bArr11.length > 0) {
                        c27Var3.parseFrom(bArr11);
                    }
                    kv3Var.f403498x = c27Var3;
                }
                return 0;
            case 20:
                kv3Var.f403499y = aVar3.g(iIntValue);
                return 0;
            case 21:
            default:
                return -1;
            case 22:
                kv3Var.f403500z = aVar3.k(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    iv3 iv3Var3 = new iv3();
                    if (bArr12 != null && bArr12.length > 0) {
                        iv3Var3.parseFrom(bArr12);
                    }
                    kv3Var.A = iv3Var3;
                }
                return 0;
            case 24:
                kv3Var.B = aVar3.c(iIntValue);
                return 0;
            case 25:
                kv3Var.C = aVar3.c(iIntValue);
                return 0;
        }
    }
}
