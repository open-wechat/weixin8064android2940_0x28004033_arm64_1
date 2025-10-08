package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class f96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f398894d;

    /* renamed from: e */
    public String f398895e;

    /* renamed from: f */
    public String f398896f;

    /* renamed from: g */
    public LinkedList f398897g = new LinkedList();

    /* renamed from: h */
    public String f398898h;

    /* renamed from: i */
    public String f398899i;

    /* renamed from: m */
    public String f398900m;

    /* renamed from: n */
    public String f398901n;

    /* renamed from: o */
    public boolean f398902o;

    /* renamed from: p */
    public String f398903p;

    /* renamed from: q */
    public int f398904q;

    /* renamed from: r */
    public String f398905r;

    /* renamed from: s */
    public String f398906s;

    /* renamed from: t */
    public String f398907t;

    /* renamed from: u */
    public int f398908u;

    /* renamed from: v */
    public String f398909v;

    /* renamed from: w */
    public int f398910w;

    /* renamed from: x */
    public e96 f398911x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f96)) {
            return false;
        }
        f96 f96Var = (f96) fVar;
        return oy0.f.a(Integer.valueOf(this.f398894d), Integer.valueOf(f96Var.f398894d)) && oy0.f.a(this.f398895e, f96Var.f398895e) && oy0.f.a(this.f398896f, f96Var.f398896f) && oy0.f.a(this.f398897g, f96Var.f398897g) && oy0.f.a(this.f398898h, f96Var.f398898h) && oy0.f.a(this.f398899i, f96Var.f398899i) && oy0.f.a(this.f398900m, f96Var.f398900m) && oy0.f.a(this.f398901n, f96Var.f398901n) && oy0.f.a(Boolean.valueOf(this.f398902o), Boolean.valueOf(f96Var.f398902o)) && oy0.f.a(this.f398903p, f96Var.f398903p) && oy0.f.a(Integer.valueOf(this.f398904q), Integer.valueOf(f96Var.f398904q)) && oy0.f.a(this.f398905r, f96Var.f398905r) && oy0.f.a(this.f398906s, f96Var.f398906s) && oy0.f.a(this.f398907t, f96Var.f398907t) && oy0.f.a(Integer.valueOf(this.f398908u), Integer.valueOf(f96Var.f398908u)) && oy0.f.a(this.f398909v, f96Var.f398909v) && oy0.f.a(Integer.valueOf(this.f398910w), Integer.valueOf(f96Var.f398910w)) && oy0.f.a(this.f398911x, f96Var.f398911x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398894d);
            String str = this.f398895e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398896f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 1, this.f398897g);
            String str3 = this.f398898h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f398899i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f398900m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f398901n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.a(9, this.f398902o);
            String str7 = this.f398903p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.e(11, this.f398904q);
            String str8 = this.f398905r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            String str9 = this.f398906s;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            String str10 = this.f398907t;
            if (str10 != null) {
                aVar.j(14, str10);
            }
            aVar.e(15, this.f398908u);
            String str11 = this.f398909v;
            if (str11 != null) {
                aVar.j(16, str11);
            }
            aVar.e(17, this.f398910w);
            e96 e96Var = this.f398911x;
            if (e96Var != null) {
                aVar.i(18, e96Var.computeSize());
                this.f398911x.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398894d) + 0;
            String str12 = this.f398895e;
            if (str12 != null) {
                iE += gl5.a.j(2, str12);
            }
            String str13 = this.f398896f;
            if (str13 != null) {
                iE += gl5.a.j(3, str13);
            }
            int iG = iE + gl5.a.g(4, 1, this.f398897g);
            String str14 = this.f398898h;
            if (str14 != null) {
                iG += gl5.a.j(5, str14);
            }
            String str15 = this.f398899i;
            if (str15 != null) {
                iG += gl5.a.j(6, str15);
            }
            String str16 = this.f398900m;
            if (str16 != null) {
                iG += gl5.a.j(7, str16);
            }
            String str17 = this.f398901n;
            if (str17 != null) {
                iG += gl5.a.j(8, str17);
            }
            int iA = iG + gl5.a.a(9, this.f398902o);
            String str18 = this.f398903p;
            if (str18 != null) {
                iA += gl5.a.j(10, str18);
            }
            int iE2 = iA + gl5.a.e(11, this.f398904q);
            String str19 = this.f398905r;
            if (str19 != null) {
                iE2 += gl5.a.j(12, str19);
            }
            String str20 = this.f398906s;
            if (str20 != null) {
                iE2 += gl5.a.j(13, str20);
            }
            String str21 = this.f398907t;
            if (str21 != null) {
                iE2 += gl5.a.j(14, str21);
            }
            int iE3 = iE2 + gl5.a.e(15, this.f398908u);
            String str22 = this.f398909v;
            if (str22 != null) {
                iE3 += gl5.a.j(16, str22);
            }
            int iE4 = iE3 + gl5.a.e(17, this.f398910w);
            e96 e96Var2 = this.f398911x;
            return e96Var2 != null ? iE4 + gl5.a.i(18, e96Var2.computeSize()) : iE4;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f398897g.clear();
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
        f96 f96Var = (f96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f96Var.f398894d = aVar3.g(iIntValue);
                return 0;
            case 2:
                f96Var.f398895e = aVar3.k(iIntValue);
                return 0;
            case 3:
                f96Var.f398896f = aVar3.k(iIntValue);
                return 0;
            case 4:
                f96Var.f398897g.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                f96Var.f398898h = aVar3.k(iIntValue);
                return 0;
            case 6:
                f96Var.f398899i = aVar3.k(iIntValue);
                return 0;
            case 7:
                f96Var.f398900m = aVar3.k(iIntValue);
                return 0;
            case 8:
                f96Var.f398901n = aVar3.k(iIntValue);
                return 0;
            case 9:
                f96Var.f398902o = aVar3.c(iIntValue);
                return 0;
            case 10:
                f96Var.f398903p = aVar3.k(iIntValue);
                return 0;
            case 11:
                f96Var.f398904q = aVar3.g(iIntValue);
                return 0;
            case 12:
                f96Var.f398905r = aVar3.k(iIntValue);
                return 0;
            case 13:
                f96Var.f398906s = aVar3.k(iIntValue);
                return 0;
            case 14:
                f96Var.f398907t = aVar3.k(iIntValue);
                return 0;
            case 15:
                f96Var.f398908u = aVar3.g(iIntValue);
                return 0;
            case 16:
                f96Var.f398909v = aVar3.k(iIntValue);
                return 0;
            case 17:
                f96Var.f398910w = aVar3.g(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    e96 e96Var3 = new e96();
                    if (bArr2 != null && bArr2.length > 0) {
                        e96Var3.parseFrom(bArr2);
                    }
                    f96Var.f398911x = e96Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
