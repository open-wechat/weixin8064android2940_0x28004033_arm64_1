package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class xq5 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public String C;
    public i70 D;
    public String E;

    /* renamed from: d, reason: collision with root package name */
    public String f414557d;

    /* renamed from: e, reason: collision with root package name */
    public String f414558e;

    /* renamed from: f, reason: collision with root package name */
    public String f414559f;

    /* renamed from: g, reason: collision with root package name */
    public String f414560g;

    /* renamed from: h, reason: collision with root package name */
    public String f414561h;

    /* renamed from: i, reason: collision with root package name */
    public String f414562i;

    /* renamed from: m, reason: collision with root package name */
    public int f414563m;

    /* renamed from: n, reason: collision with root package name */
    public int f414564n;

    /* renamed from: o, reason: collision with root package name */
    public int f414565o;

    /* renamed from: p, reason: collision with root package name */
    public nh5 f414566p;

    /* renamed from: q, reason: collision with root package name */
    public int f414567q;

    /* renamed from: r, reason: collision with root package name */
    public String f414568r;

    /* renamed from: s, reason: collision with root package name */
    public String f414569s;

    /* renamed from: t, reason: collision with root package name */
    public int f414570t;

    /* renamed from: u, reason: collision with root package name */
    public int f414571u;

    /* renamed from: v, reason: collision with root package name */
    public String f414572v;

    /* renamed from: w, reason: collision with root package name */
    public String f414573w;

    /* renamed from: x, reason: collision with root package name */
    public int f414574x;

    /* renamed from: y, reason: collision with root package name */
    public fy5 f414575y;

    /* renamed from: z, reason: collision with root package name */
    public String f414576z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xq5)) {
            return false;
        }
        xq5 xq5Var = (xq5) fVar;
        return oy0.f.a(this.f414557d, xq5Var.f414557d) && oy0.f.a(this.f414558e, xq5Var.f414558e) && oy0.f.a(this.f414559f, xq5Var.f414559f) && oy0.f.a(this.f414560g, xq5Var.f414560g) && oy0.f.a(this.f414561h, xq5Var.f414561h) && oy0.f.a(this.f414562i, xq5Var.f414562i) && oy0.f.a(Integer.valueOf(this.f414563m), Integer.valueOf(xq5Var.f414563m)) && oy0.f.a(Integer.valueOf(this.f414564n), Integer.valueOf(xq5Var.f414564n)) && oy0.f.a(Integer.valueOf(this.f414565o), Integer.valueOf(xq5Var.f414565o)) && oy0.f.a(this.f414566p, xq5Var.f414566p) && oy0.f.a(Integer.valueOf(this.f414567q), Integer.valueOf(xq5Var.f414567q)) && oy0.f.a(this.f414568r, xq5Var.f414568r) && oy0.f.a(this.f414569s, xq5Var.f414569s) && oy0.f.a(Integer.valueOf(this.f414570t), Integer.valueOf(xq5Var.f414570t)) && oy0.f.a(Integer.valueOf(this.f414571u), Integer.valueOf(xq5Var.f414571u)) && oy0.f.a(this.f414572v, xq5Var.f414572v) && oy0.f.a(this.f414573w, xq5Var.f414573w) && oy0.f.a(Integer.valueOf(this.f414574x), Integer.valueOf(xq5Var.f414574x)) && oy0.f.a(this.f414575y, xq5Var.f414575y) && oy0.f.a(this.f414576z, xq5Var.f414576z) && oy0.f.a(this.A, xq5Var.A) && oy0.f.a(this.B, xq5Var.B) && oy0.f.a(this.C, xq5Var.C) && oy0.f.a(this.D, xq5Var.D) && oy0.f.a(this.E, xq5Var.E);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414557d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414558e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414559f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f414560g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f414561h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f414562i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f414563m);
            aVar.e(8, this.f414564n);
            aVar.e(9, this.f414565o);
            nh5 nh5Var = this.f414566p;
            if (nh5Var != null) {
                aVar.i(10, nh5Var.computeSize());
                this.f414566p.writeFields(aVar);
            }
            aVar.e(11, this.f414567q);
            String str7 = this.f414568r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.f414569s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            aVar.e(14, this.f414570t);
            aVar.e(15, this.f414571u);
            String str9 = this.f414572v;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f414573w;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            aVar.e(21, this.f414574x);
            fy5 fy5Var = this.f414575y;
            if (fy5Var != null) {
                aVar.i(22, fy5Var.computeSize());
                this.f414575y.writeFields(aVar);
            }
            String str11 = this.f414576z;
            if (str11 != null) {
                aVar.j(23, str11);
            }
            String str12 = this.A;
            if (str12 != null) {
                aVar.j(24, str12);
            }
            String str13 = this.B;
            if (str13 != null) {
                aVar.j(25, str13);
            }
            String str14 = this.C;
            if (str14 != null) {
                aVar.j(26, str14);
            }
            i70 i70Var = this.D;
            if (i70Var != null) {
                aVar.i(27, i70Var.computeSize());
                this.D.writeFields(aVar);
            }
            String str15 = this.E;
            if (str15 != null) {
                aVar.j(28, str15);
            }
            return 0;
        }
        if (i16 == 1) {
            String str16 = this.f414557d;
            int iJ = str16 != null ? gl5.a.j(1, str16) + 0 : 0;
            String str17 = this.f414558e;
            if (str17 != null) {
                iJ += gl5.a.j(2, str17);
            }
            String str18 = this.f414559f;
            if (str18 != null) {
                iJ += gl5.a.j(3, str18);
            }
            String str19 = this.f414560g;
            if (str19 != null) {
                iJ += gl5.a.j(4, str19);
            }
            String str20 = this.f414561h;
            if (str20 != null) {
                iJ += gl5.a.j(5, str20);
            }
            String str21 = this.f414562i;
            if (str21 != null) {
                iJ += gl5.a.j(6, str21);
            }
            int iE = iJ + gl5.a.e(7, this.f414563m) + gl5.a.e(8, this.f414564n) + gl5.a.e(9, this.f414565o);
            nh5 nh5Var2 = this.f414566p;
            if (nh5Var2 != null) {
                iE += gl5.a.i(10, nh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(11, this.f414567q);
            String str22 = this.f414568r;
            if (str22 != null) {
                iE2 += gl5.a.j(12, str22);
            }
            String str23 = this.f414569s;
            if (str23 != null) {
                iE2 += gl5.a.j(13, str23);
            }
            int iE3 = iE2 + gl5.a.e(14, this.f414570t) + gl5.a.e(15, this.f414571u);
            String str24 = this.f414572v;
            if (str24 != null) {
                iE3 += gl5.a.j(16, str24);
            }
            String str25 = this.f414573w;
            if (str25 != null) {
                iE3 += gl5.a.j(17, str25);
            }
            int iE4 = iE3 + gl5.a.e(21, this.f414574x);
            fy5 fy5Var2 = this.f414575y;
            if (fy5Var2 != null) {
                iE4 += gl5.a.i(22, fy5Var2.computeSize());
            }
            String str26 = this.f414576z;
            if (str26 != null) {
                iE4 += gl5.a.j(23, str26);
            }
            String str27 = this.A;
            if (str27 != null) {
                iE4 += gl5.a.j(24, str27);
            }
            String str28 = this.B;
            if (str28 != null) {
                iE4 += gl5.a.j(25, str28);
            }
            String str29 = this.C;
            if (str29 != null) {
                iE4 += gl5.a.j(26, str29);
            }
            i70 i70Var2 = this.D;
            if (i70Var2 != null) {
                iE4 += gl5.a.i(27, i70Var2.computeSize());
            }
            String str30 = this.E;
            return str30 != null ? iE4 + gl5.a.j(28, str30) : iE4;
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
        xq5 xq5Var = (xq5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xq5Var.f414557d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xq5Var.f414558e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xq5Var.f414559f = aVar3.k(iIntValue);
                return 0;
            case 4:
                xq5Var.f414560g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xq5Var.f414561h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xq5Var.f414562i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xq5Var.f414563m = aVar3.g(iIntValue);
                return 0;
            case 8:
                xq5Var.f414564n = aVar3.g(iIntValue);
                return 0;
            case 9:
                xq5Var.f414565o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    xq5Var.f414566p = nh5Var3;
                }
                return 0;
            case 11:
                xq5Var.f414567q = aVar3.g(iIntValue);
                return 0;
            case 12:
                xq5Var.f414568r = aVar3.k(iIntValue);
                return 0;
            case 13:
                xq5Var.f414569s = aVar3.k(iIntValue);
                return 0;
            case 14:
                xq5Var.f414570t = aVar3.g(iIntValue);
                return 0;
            case 15:
                xq5Var.f414571u = aVar3.g(iIntValue);
                return 0;
            case 16:
                xq5Var.f414572v = aVar3.k(iIntValue);
                return 0;
            case 17:
                xq5Var.f414573w = aVar3.k(iIntValue);
                return 0;
            case 18:
            case 19:
            case 20:
            default:
                return -1;
            case 21:
                xq5Var.f414574x = aVar3.g(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fy5 fy5Var3 = new fy5();
                    if (bArr2 != null && bArr2.length > 0) {
                        fy5Var3.parseFrom(bArr2);
                    }
                    xq5Var.f414575y = fy5Var3;
                }
                return 0;
            case 23:
                xq5Var.f414576z = aVar3.k(iIntValue);
                return 0;
            case 24:
                xq5Var.A = aVar3.k(iIntValue);
                return 0;
            case 25:
                xq5Var.B = aVar3.k(iIntValue);
                return 0;
            case 26:
                xq5Var.C = aVar3.k(iIntValue);
                return 0;
            case 27:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    i70 i70Var3 = new i70();
                    if (bArr3 != null && bArr3.length > 0) {
                        i70Var3.parseFrom(bArr3);
                    }
                    xq5Var.D = i70Var3;
                }
                return 0;
            case 28:
                xq5Var.E = aVar3.k(iIntValue);
                return 0;
        }
    }
}
