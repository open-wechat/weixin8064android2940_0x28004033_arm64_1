package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class pv3 extends com.tencent.mm.protobuf.f {
    public String A;
    public i70 B;
    public String C;
    public int D;
    public int E;

    /* renamed from: d, reason: collision with root package name */
    public String f407688d;

    /* renamed from: e, reason: collision with root package name */
    public String f407689e;

    /* renamed from: f, reason: collision with root package name */
    public String f407690f;

    /* renamed from: g, reason: collision with root package name */
    public String f407691g;

    /* renamed from: h, reason: collision with root package name */
    public String f407692h;

    /* renamed from: i, reason: collision with root package name */
    public String f407693i;

    /* renamed from: m, reason: collision with root package name */
    public int f407694m;

    /* renamed from: n, reason: collision with root package name */
    public int f407695n;

    /* renamed from: o, reason: collision with root package name */
    public int f407696o;

    /* renamed from: p, reason: collision with root package name */
    public String f407697p;

    /* renamed from: q, reason: collision with root package name */
    public String f407698q;

    /* renamed from: r, reason: collision with root package name */
    public String f407699r;

    /* renamed from: s, reason: collision with root package name */
    public String f407700s;

    /* renamed from: t, reason: collision with root package name */
    public String f407701t;

    /* renamed from: u, reason: collision with root package name */
    public int f407702u;

    /* renamed from: v, reason: collision with root package name */
    public int f407703v;

    /* renamed from: w, reason: collision with root package name */
    public fy5 f407704w;

    /* renamed from: x, reason: collision with root package name */
    public String f407705x;

    /* renamed from: y, reason: collision with root package name */
    public String f407706y;

    /* renamed from: z, reason: collision with root package name */
    public String f407707z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pv3)) {
            return false;
        }
        pv3 pv3Var = (pv3) fVar;
        return oy0.f.a(this.f407688d, pv3Var.f407688d) && oy0.f.a(this.f407689e, pv3Var.f407689e) && oy0.f.a(this.f407690f, pv3Var.f407690f) && oy0.f.a(this.f407691g, pv3Var.f407691g) && oy0.f.a(this.f407692h, pv3Var.f407692h) && oy0.f.a(this.f407693i, pv3Var.f407693i) && oy0.f.a(Integer.valueOf(this.f407694m), Integer.valueOf(pv3Var.f407694m)) && oy0.f.a(Integer.valueOf(this.f407695n), Integer.valueOf(pv3Var.f407695n)) && oy0.f.a(Integer.valueOf(this.f407696o), Integer.valueOf(pv3Var.f407696o)) && oy0.f.a(this.f407697p, pv3Var.f407697p) && oy0.f.a(this.f407698q, pv3Var.f407698q) && oy0.f.a(this.f407699r, pv3Var.f407699r) && oy0.f.a(this.f407700s, pv3Var.f407700s) && oy0.f.a(this.f407701t, pv3Var.f407701t) && oy0.f.a(Integer.valueOf(this.f407702u), Integer.valueOf(pv3Var.f407702u)) && oy0.f.a(Integer.valueOf(this.f407703v), Integer.valueOf(pv3Var.f407703v)) && oy0.f.a(this.f407704w, pv3Var.f407704w) && oy0.f.a(this.f407705x, pv3Var.f407705x) && oy0.f.a(this.f407706y, pv3Var.f407706y) && oy0.f.a(this.f407707z, pv3Var.f407707z) && oy0.f.a(this.A, pv3Var.A) && oy0.f.a(this.B, pv3Var.B) && oy0.f.a(this.C, pv3Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(pv3Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(pv3Var.E));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407688d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407689e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407690f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407691g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f407692h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f407693i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f407694m);
            aVar.e(8, this.f407695n);
            aVar.e(9, this.f407696o);
            String str7 = this.f407697p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f407698q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f407699r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f407700s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f407701t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            aVar.e(15, this.f407702u);
            aVar.e(19, this.f407703v);
            fy5 fy5Var = this.f407704w;
            if (fy5Var != null) {
                aVar.i(20, fy5Var.computeSize());
                this.f407704w.writeFields(aVar);
            }
            String str12 = this.f407705x;
            if (str12 != null) {
                aVar.j(21, str12);
            }
            String str13 = this.f407706y;
            if (str13 != null) {
                aVar.j(22, str13);
            }
            String str14 = this.f407707z;
            if (str14 != null) {
                aVar.j(23, str14);
            }
            String str15 = this.A;
            if (str15 != null) {
                aVar.j(24, str15);
            }
            i70 i70Var = this.B;
            if (i70Var != null) {
                aVar.i(25, i70Var.computeSize());
                this.B.writeFields(aVar);
            }
            String str16 = this.C;
            if (str16 != null) {
                aVar.j(26, str16);
            }
            aVar.e(27, this.D);
            aVar.e(28, this.E);
            return 0;
        }
        if (i16 == 1) {
            String str17 = this.f407688d;
            int iJ = str17 != null ? gl5.a.j(1, str17) + 0 : 0;
            String str18 = this.f407689e;
            if (str18 != null) {
                iJ += gl5.a.j(2, str18);
            }
            String str19 = this.f407690f;
            if (str19 != null) {
                iJ += gl5.a.j(3, str19);
            }
            String str20 = this.f407691g;
            if (str20 != null) {
                iJ += gl5.a.j(4, str20);
            }
            String str21 = this.f407692h;
            if (str21 != null) {
                iJ += gl5.a.j(5, str21);
            }
            String str22 = this.f407693i;
            if (str22 != null) {
                iJ += gl5.a.j(6, str22);
            }
            int iE = iJ + gl5.a.e(7, this.f407694m) + gl5.a.e(8, this.f407695n) + gl5.a.e(9, this.f407696o);
            String str23 = this.f407697p;
            if (str23 != null) {
                iE += gl5.a.j(10, str23);
            }
            String str24 = this.f407698q;
            if (str24 != null) {
                iE += gl5.a.j(11, str24);
            }
            String str25 = this.f407699r;
            if (str25 != null) {
                iE += gl5.a.j(12, str25);
            }
            String str26 = this.f407700s;
            if (str26 != null) {
                iE += gl5.a.j(13, str26);
            }
            String str27 = this.f407701t;
            if (str27 != null) {
                iE += gl5.a.j(14, str27);
            }
            int iE2 = iE + gl5.a.e(15, this.f407702u) + gl5.a.e(19, this.f407703v);
            fy5 fy5Var2 = this.f407704w;
            if (fy5Var2 != null) {
                iE2 += gl5.a.i(20, fy5Var2.computeSize());
            }
            String str28 = this.f407705x;
            if (str28 != null) {
                iE2 += gl5.a.j(21, str28);
            }
            String str29 = this.f407706y;
            if (str29 != null) {
                iE2 += gl5.a.j(22, str29);
            }
            String str30 = this.f407707z;
            if (str30 != null) {
                iE2 += gl5.a.j(23, str30);
            }
            String str31 = this.A;
            if (str31 != null) {
                iE2 += gl5.a.j(24, str31);
            }
            i70 i70Var2 = this.B;
            if (i70Var2 != null) {
                iE2 += gl5.a.i(25, i70Var2.computeSize());
            }
            String str32 = this.C;
            if (str32 != null) {
                iE2 += gl5.a.j(26, str32);
            }
            return iE2 + gl5.a.e(27, this.D) + gl5.a.e(28, this.E);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        pv3 pv3Var = (pv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pv3Var.f407688d = aVar3.k(iIntValue);
                return 0;
            case 2:
                pv3Var.f407689e = aVar3.k(iIntValue);
                return 0;
            case 3:
                pv3Var.f407690f = aVar3.k(iIntValue);
                return 0;
            case 4:
                pv3Var.f407691g = aVar3.k(iIntValue);
                return 0;
            case 5:
                pv3Var.f407692h = aVar3.k(iIntValue);
                return 0;
            case 6:
                pv3Var.f407693i = aVar3.k(iIntValue);
                return 0;
            case 7:
                pv3Var.f407694m = aVar3.g(iIntValue);
                return 0;
            case 8:
                pv3Var.f407695n = aVar3.g(iIntValue);
                return 0;
            case 9:
                pv3Var.f407696o = aVar3.g(iIntValue);
                return 0;
            case 10:
                pv3Var.f407697p = aVar3.k(iIntValue);
                return 0;
            case 11:
                pv3Var.f407698q = aVar3.k(iIntValue);
                return 0;
            case 12:
                pv3Var.f407699r = aVar3.k(iIntValue);
                return 0;
            case 13:
                pv3Var.f407700s = aVar3.k(iIntValue);
                return 0;
            case 14:
                pv3Var.f407701t = aVar3.k(iIntValue);
                return 0;
            case 15:
                pv3Var.f407702u = aVar3.g(iIntValue);
                return 0;
            case 16:
            case 17:
            case 18:
            default:
                return -1;
            case 19:
                pv3Var.f407703v = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fy5 fy5Var3 = new fy5();
                    if (bArr != null && bArr.length > 0) {
                        fy5Var3.parseFrom(bArr);
                    }
                    pv3Var.f407704w = fy5Var3;
                }
                return 0;
            case 21:
                pv3Var.f407705x = aVar3.k(iIntValue);
                return 0;
            case 22:
                pv3Var.f407706y = aVar3.k(iIntValue);
                return 0;
            case 23:
                pv3Var.f407707z = aVar3.k(iIntValue);
                return 0;
            case 24:
                pv3Var.A = aVar3.k(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    i70 i70Var3 = new i70();
                    if (bArr2 != null && bArr2.length > 0) {
                        i70Var3.parseFrom(bArr2);
                    }
                    pv3Var.B = i70Var3;
                }
                return 0;
            case 26:
                pv3Var.C = aVar3.k(iIntValue);
                return 0;
            case 27:
                pv3Var.D = aVar3.g(iIntValue);
                return 0;
            case 28:
                pv3Var.E = aVar3.g(iIntValue);
                return 0;
        }
    }
}
