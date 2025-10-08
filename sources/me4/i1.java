package me4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class i1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f304530d;

    /* renamed from: e */
    public int f304531e;

    /* renamed from: f */
    public long f304532f;

    /* renamed from: g */
    public String f304533g;

    /* renamed from: h */
    public String f304534h;

    /* renamed from: i */
    public String f304535i;

    /* renamed from: m */
    public String f304536m;

    /* renamed from: n */
    public String f304537n;

    /* renamed from: o */
    public String f304538o;

    /* renamed from: p */
    public double f304539p;

    /* renamed from: q */
    public double f304540q;

    /* renamed from: r */
    public int f304541r;

    /* renamed from: s */
    public String f304542s;

    /* renamed from: t */
    public String f304543t;

    /* renamed from: u */
    public String f304544u;

    /* renamed from: v */
    public final LinkedList f304545v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) fVar;
        return oy0.f.a(Integer.valueOf(this.f304530d), Integer.valueOf(i1Var.f304530d)) && oy0.f.a(Integer.valueOf(this.f304531e), Integer.valueOf(i1Var.f304531e)) && oy0.f.a(Long.valueOf(this.f304532f), Long.valueOf(i1Var.f304532f)) && oy0.f.a(this.f304533g, i1Var.f304533g) && oy0.f.a(this.f304534h, i1Var.f304534h) && oy0.f.a(this.f304535i, i1Var.f304535i) && oy0.f.a(this.f304536m, i1Var.f304536m) && oy0.f.a(this.f304537n, i1Var.f304537n) && oy0.f.a(this.f304538o, i1Var.f304538o) && oy0.f.a(Double.valueOf(this.f304539p), Double.valueOf(i1Var.f304539p)) && oy0.f.a(Double.valueOf(this.f304540q), Double.valueOf(i1Var.f304540q)) && oy0.f.a(Integer.valueOf(this.f304541r), Integer.valueOf(i1Var.f304541r)) && oy0.f.a(this.f304542s, i1Var.f304542s) && oy0.f.a(this.f304543t, i1Var.f304543t) && oy0.f.a(this.f304544u, i1Var.f304544u) && oy0.f.a(this.f304545v, i1Var.f304545v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f304545v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f304530d);
            aVar.e(2, this.f304531e);
            aVar.h(3, this.f304532f);
            String str = this.f304533g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f304534h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f304535i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f304536m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f304537n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f304538o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.c(10, this.f304539p);
            aVar.c(11, this.f304540q);
            aVar.e(12, this.f304541r);
            String str7 = this.f304542s;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f304543t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            String str9 = this.f304544u;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            aVar.g(17, 6, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f304530d) + 0 + gl5.a.e(2, this.f304531e) + gl5.a.h(3, this.f304532f);
            String str10 = this.f304533g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f304534h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f304535i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f304536m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f304537n;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            String str15 = this.f304538o;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            int iC = iE + gl5.a.c(10, this.f304539p) + gl5.a.c(11, this.f304540q) + gl5.a.e(12, this.f304541r);
            String str16 = this.f304542s;
            if (str16 != null) {
                iC += gl5.a.j(13, str16);
            }
            String str17 = this.f304543t;
            if (str17 != null) {
                iC += gl5.a.j(14, str17);
            }
            String str18 = this.f304544u;
            if (str18 != null) {
                iC += gl5.a.j(16, str18);
            }
            return iC + gl5.a.g(17, 6, linkedList);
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
        i1 i1Var = (i1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                i1Var.f304530d = aVar3.g(iIntValue);
                return 0;
            case 2:
                i1Var.f304531e = aVar3.g(iIntValue);
                return 0;
            case 3:
                i1Var.f304532f = aVar3.i(iIntValue);
                return 0;
            case 4:
                i1Var.f304533g = aVar3.k(iIntValue);
                return 0;
            case 5:
                i1Var.f304534h = aVar3.k(iIntValue);
                return 0;
            case 6:
                i1Var.f304535i = aVar3.k(iIntValue);
                return 0;
            case 7:
                i1Var.f304536m = aVar3.k(iIntValue);
                return 0;
            case 8:
                i1Var.f304537n = aVar3.k(iIntValue);
                return 0;
            case 9:
                i1Var.f304538o = aVar3.k(iIntValue);
                return 0;
            case 10:
                i1Var.f304539p = aVar3.e(iIntValue);
                return 0;
            case 11:
                i1Var.f304540q = aVar3.e(iIntValue);
                return 0;
            case 12:
                i1Var.f304541r = aVar3.g(iIntValue);
                return 0;
            case 13:
                i1Var.f304542s = aVar3.k(iIntValue);
                return 0;
            case 14:
                i1Var.f304543t = aVar3.k(iIntValue);
                return 0;
            case 15:
            default:
                return -1;
            case 16:
                i1Var.f304544u = aVar3.k(iIntValue);
                return 0;
            case 17:
                i1Var.f304545v.add(aVar3.d(iIntValue));
                return 0;
        }
    }
}
