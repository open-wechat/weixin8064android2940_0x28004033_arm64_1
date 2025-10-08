package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class em3 extends com.tencent.mm.protobuf.f {
    public int A;
    public String B;
    public String C;
    public String D;
    public fx3 E;
    public int F;

    /* renamed from: d */
    public String f398296d;

    /* renamed from: e */
    public int f398297e;

    /* renamed from: f */
    public String f398298f;

    /* renamed from: g */
    public fm3 f398299g;

    /* renamed from: h */
    public String f398300h;

    /* renamed from: i */
    public int f398301i;

    /* renamed from: m */
    public int f398302m;

    /* renamed from: n */
    public long f398303n;

    /* renamed from: o */
    public int f398304o;

    /* renamed from: p */
    public int f398305p;

    /* renamed from: q */
    public String f398306q;

    /* renamed from: r */
    public String f398307r;

    /* renamed from: s */
    public int f398308s;

    /* renamed from: t */
    public String f398309t;

    /* renamed from: u */
    public String f398310u;

    /* renamed from: v */
    public String f398311v;

    /* renamed from: w */
    public String f398312w;

    /* renamed from: x */
    public String f398313x;

    /* renamed from: y */
    public int f398314y;

    /* renamed from: z */
    public long f398315z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof em3)) {
            return false;
        }
        em3 em3Var = (em3) fVar;
        return oy0.f.a(this.f398296d, em3Var.f398296d) && oy0.f.a(Integer.valueOf(this.f398297e), Integer.valueOf(em3Var.f398297e)) && oy0.f.a(this.f398298f, em3Var.f398298f) && oy0.f.a(this.f398299g, em3Var.f398299g) && oy0.f.a(this.f398300h, em3Var.f398300h) && oy0.f.a(Integer.valueOf(this.f398301i), Integer.valueOf(em3Var.f398301i)) && oy0.f.a(Integer.valueOf(this.f398302m), Integer.valueOf(em3Var.f398302m)) && oy0.f.a(Long.valueOf(this.f398303n), Long.valueOf(em3Var.f398303n)) && oy0.f.a(Integer.valueOf(this.f398304o), Integer.valueOf(em3Var.f398304o)) && oy0.f.a(Integer.valueOf(this.f398305p), Integer.valueOf(em3Var.f398305p)) && oy0.f.a(this.f398306q, em3Var.f398306q) && oy0.f.a(this.f398307r, em3Var.f398307r) && oy0.f.a(Integer.valueOf(this.f398308s), Integer.valueOf(em3Var.f398308s)) && oy0.f.a(this.f398309t, em3Var.f398309t) && oy0.f.a(this.f398310u, em3Var.f398310u) && oy0.f.a(this.f398311v, em3Var.f398311v) && oy0.f.a(this.f398312w, em3Var.f398312w) && oy0.f.a(this.f398313x, em3Var.f398313x) && oy0.f.a(Integer.valueOf(this.f398314y), Integer.valueOf(em3Var.f398314y)) && oy0.f.a(Long.valueOf(this.f398315z), Long.valueOf(em3Var.f398315z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(em3Var.A)) && oy0.f.a(this.B, em3Var.B) && oy0.f.a(this.C, em3Var.C) && oy0.f.a(this.D, em3Var.D) && oy0.f.a(this.E, em3Var.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(em3Var.F));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398296d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398297e);
            String str2 = this.f398298f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            fm3 fm3Var = this.f398299g;
            if (fm3Var != null) {
                aVar.i(4, fm3Var.computeSize());
                this.f398299g.writeFields(aVar);
            }
            String str3 = this.f398300h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f398301i);
            aVar.e(7, this.f398302m);
            aVar.h(8, this.f398303n);
            aVar.e(9, this.f398304o);
            aVar.e(10, this.f398305p);
            String str4 = this.f398306q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f398307r;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            aVar.e(13, this.f398308s);
            String str6 = this.f398309t;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            String str7 = this.f398310u;
            if (str7 != null) {
                aVar.j(15, str7);
            }
            String str8 = this.f398311v;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            String str9 = this.f398312w;
            if (str9 != null) {
                aVar.j(17, str9);
            }
            String str10 = this.f398313x;
            if (str10 != null) {
                aVar.j(18, str10);
            }
            aVar.e(19, this.f398314y);
            aVar.h(20, this.f398315z);
            aVar.e(21, this.A);
            String str11 = this.B;
            if (str11 != null) {
                aVar.j(22, str11);
            }
            String str12 = this.C;
            if (str12 != null) {
                aVar.j(23, str12);
            }
            String str13 = this.D;
            if (str13 != null) {
                aVar.j(24, str13);
            }
            fx3 fx3Var = this.E;
            if (fx3Var != null) {
                aVar.i(25, fx3Var.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.e(26, this.F);
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f398296d;
            int iJ = (str14 != null ? gl5.a.j(1, str14) + 0 : 0) + gl5.a.e(2, this.f398297e);
            String str15 = this.f398298f;
            if (str15 != null) {
                iJ += gl5.a.j(3, str15);
            }
            fm3 fm3Var2 = this.f398299g;
            if (fm3Var2 != null) {
                iJ += gl5.a.i(4, fm3Var2.computeSize());
            }
            String str16 = this.f398300h;
            if (str16 != null) {
                iJ += gl5.a.j(5, str16);
            }
            int iE = iJ + gl5.a.e(6, this.f398301i) + gl5.a.e(7, this.f398302m) + gl5.a.h(8, this.f398303n) + gl5.a.e(9, this.f398304o) + gl5.a.e(10, this.f398305p);
            String str17 = this.f398306q;
            if (str17 != null) {
                iE += gl5.a.j(11, str17);
            }
            String str18 = this.f398307r;
            if (str18 != null) {
                iE += gl5.a.j(12, str18);
            }
            int iE2 = iE + gl5.a.e(13, this.f398308s);
            String str19 = this.f398309t;
            if (str19 != null) {
                iE2 += gl5.a.j(14, str19);
            }
            String str20 = this.f398310u;
            if (str20 != null) {
                iE2 += gl5.a.j(15, str20);
            }
            String str21 = this.f398311v;
            if (str21 != null) {
                iE2 += gl5.a.j(16, str21);
            }
            String str22 = this.f398312w;
            if (str22 != null) {
                iE2 += gl5.a.j(17, str22);
            }
            String str23 = this.f398313x;
            if (str23 != null) {
                iE2 += gl5.a.j(18, str23);
            }
            int iE3 = iE2 + gl5.a.e(19, this.f398314y) + gl5.a.h(20, this.f398315z) + gl5.a.e(21, this.A);
            String str24 = this.B;
            if (str24 != null) {
                iE3 += gl5.a.j(22, str24);
            }
            String str25 = this.C;
            if (str25 != null) {
                iE3 += gl5.a.j(23, str25);
            }
            String str26 = this.D;
            if (str26 != null) {
                iE3 += gl5.a.j(24, str26);
            }
            fx3 fx3Var2 = this.E;
            if (fx3Var2 != null) {
                iE3 += gl5.a.i(25, fx3Var2.computeSize());
            }
            return iE3 + gl5.a.e(26, this.F);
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
        em3 em3Var = (em3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                em3Var.f398296d = aVar3.k(iIntValue);
                return 0;
            case 2:
                em3Var.f398297e = aVar3.g(iIntValue);
                return 0;
            case 3:
                em3Var.f398298f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fm3 fm3Var3 = new fm3();
                    if (bArr != null && bArr.length > 0) {
                        fm3Var3.parseFrom(bArr);
                    }
                    em3Var.f398299g = fm3Var3;
                }
                return 0;
            case 5:
                em3Var.f398300h = aVar3.k(iIntValue);
                return 0;
            case 6:
                em3Var.f398301i = aVar3.g(iIntValue);
                return 0;
            case 7:
                em3Var.f398302m = aVar3.g(iIntValue);
                return 0;
            case 8:
                em3Var.f398303n = aVar3.i(iIntValue);
                return 0;
            case 9:
                em3Var.f398304o = aVar3.g(iIntValue);
                return 0;
            case 10:
                em3Var.f398305p = aVar3.g(iIntValue);
                return 0;
            case 11:
                em3Var.f398306q = aVar3.k(iIntValue);
                return 0;
            case 12:
                em3Var.f398307r = aVar3.k(iIntValue);
                return 0;
            case 13:
                em3Var.f398308s = aVar3.g(iIntValue);
                return 0;
            case 14:
                em3Var.f398309t = aVar3.k(iIntValue);
                return 0;
            case 15:
                em3Var.f398310u = aVar3.k(iIntValue);
                return 0;
            case 16:
                em3Var.f398311v = aVar3.k(iIntValue);
                return 0;
            case 17:
                em3Var.f398312w = aVar3.k(iIntValue);
                return 0;
            case 18:
                em3Var.f398313x = aVar3.k(iIntValue);
                return 0;
            case 19:
                em3Var.f398314y = aVar3.g(iIntValue);
                return 0;
            case 20:
                em3Var.f398315z = aVar3.i(iIntValue);
                return 0;
            case 21:
                em3Var.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                em3Var.B = aVar3.k(iIntValue);
                return 0;
            case 23:
                em3Var.C = aVar3.k(iIntValue);
                return 0;
            case 24:
                em3Var.D = aVar3.k(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fx3 fx3Var3 = new fx3();
                    if (bArr2 != null && bArr2.length > 0) {
                        fx3Var3.parseFrom(bArr2);
                    }
                    em3Var.E = fx3Var3;
                }
                return 0;
            case 26:
                em3Var.F = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
