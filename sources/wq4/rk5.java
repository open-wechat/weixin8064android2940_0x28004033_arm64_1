package wq4;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public class rk5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public oh5 f409118d;

    /* renamed from: e */
    public oh5 f409119e;

    /* renamed from: f */
    public int f409120f;

    /* renamed from: g */
    public String f409121g;

    /* renamed from: h */
    public String f409122h;

    /* renamed from: i */
    public String f409123i;

    /* renamed from: m */
    public int f409124m;

    /* renamed from: n */
    public int f409125n;

    /* renamed from: o */
    public String f409126o;

    /* renamed from: p */
    public String f409127p;

    /* renamed from: q */
    public String f409128q;

    /* renamed from: r */
    public String f409129r;

    /* renamed from: s */
    public int f409130s;

    /* renamed from: t */
    public String f409131t;

    /* renamed from: u */
    public i70 f409132u;

    /* renamed from: v */
    public String f409133v;

    /* renamed from: w */
    public String f409134w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rk5)) {
            return false;
        }
        rk5 rk5Var = (rk5) fVar;
        return oy0.f.a(this.f409118d, rk5Var.f409118d) && oy0.f.a(this.f409119e, rk5Var.f409119e) && oy0.f.a(Integer.valueOf(this.f409120f), Integer.valueOf(rk5Var.f409120f)) && oy0.f.a(this.f409121g, rk5Var.f409121g) && oy0.f.a(this.f409122h, rk5Var.f409122h) && oy0.f.a(this.f409123i, rk5Var.f409123i) && oy0.f.a(Integer.valueOf(this.f409124m), Integer.valueOf(rk5Var.f409124m)) && oy0.f.a(Integer.valueOf(this.f409125n), Integer.valueOf(rk5Var.f409125n)) && oy0.f.a(this.f409126o, rk5Var.f409126o) && oy0.f.a(this.f409127p, rk5Var.f409127p) && oy0.f.a(this.f409128q, rk5Var.f409128q) && oy0.f.a(this.f409129r, rk5Var.f409129r) && oy0.f.a(Integer.valueOf(this.f409130s), Integer.valueOf(rk5Var.f409130s)) && oy0.f.a(this.f409131t, rk5Var.f409131t) && oy0.f.a(this.f409132u, rk5Var.f409132u) && oy0.f.a(this.f409133v, rk5Var.f409133v) && oy0.f.a(this.f409134w, rk5Var.f409134w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f409118d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f409118d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f409119e;
            if (oh5Var2 != null) {
                aVar.i(2, oh5Var2.computeSize());
                this.f409119e.writeFields(aVar);
            }
            aVar.e(3, this.f409120f);
            String str = this.f409121g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f409122h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f409123i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f409124m);
            aVar.e(8, this.f409125n);
            String str4 = this.f409126o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f409127p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f409128q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f409129r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            aVar.e(13, this.f409130s);
            String str8 = this.f409131t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            i70 i70Var = this.f409132u;
            if (i70Var != null) {
                aVar.i(15, i70Var.computeSize());
                this.f409132u.writeFields(aVar);
            }
            String str9 = this.f409133v;
            if (str9 != null) {
                aVar.j(16, str9);
            }
            String str10 = this.f409134w;
            if (str10 != null) {
                aVar.j(17, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var3 = this.f409118d;
            int i17 = oh5Var3 != null ? gl5.a.i(1, oh5Var3.computeSize()) + 0 : 0;
            oh5 oh5Var4 = this.f409119e;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(2, oh5Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f409120f);
            String str11 = this.f409121g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            String str12 = this.f409122h;
            if (str12 != null) {
                iE += gl5.a.j(5, str12);
            }
            String str13 = this.f409123i;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            int iE2 = iE + gl5.a.e(7, this.f409124m) + gl5.a.e(8, this.f409125n);
            String str14 = this.f409126o;
            if (str14 != null) {
                iE2 += gl5.a.j(9, str14);
            }
            String str15 = this.f409127p;
            if (str15 != null) {
                iE2 += gl5.a.j(10, str15);
            }
            String str16 = this.f409128q;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            String str17 = this.f409129r;
            if (str17 != null) {
                iE2 += gl5.a.j(12, str17);
            }
            int iE3 = iE2 + gl5.a.e(13, this.f409130s);
            String str18 = this.f409131t;
            if (str18 != null) {
                iE3 += gl5.a.j(14, str18);
            }
            i70 i70Var2 = this.f409132u;
            if (i70Var2 != null) {
                iE3 += gl5.a.i(15, i70Var2.computeSize());
            }
            String str19 = this.f409133v;
            if (str19 != null) {
                iE3 += gl5.a.j(16, str19);
            }
            String str20 = this.f409134w;
            return str20 != null ? iE3 + gl5.a.j(17, str20) : iE3;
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
        rk5 rk5Var = (rk5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    oh5 oh5Var5 = new oh5();
                    if (bArr != null && bArr.length > 0) {
                        oh5Var5.b(bArr);
                    }
                    rk5Var.f409118d = oh5Var5;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var6 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var6.b(bArr2);
                    }
                    rk5Var.f409119e = oh5Var6;
                }
                return 0;
            case 3:
                rk5Var.f409120f = aVar3.g(iIntValue);
                return 0;
            case 4:
                rk5Var.f409121g = aVar3.k(iIntValue);
                return 0;
            case 5:
                rk5Var.f409122h = aVar3.k(iIntValue);
                return 0;
            case 6:
                rk5Var.f409123i = aVar3.k(iIntValue);
                return 0;
            case 7:
                rk5Var.f409124m = aVar3.g(iIntValue);
                return 0;
            case 8:
                rk5Var.f409125n = aVar3.g(iIntValue);
                return 0;
            case 9:
                rk5Var.f409126o = aVar3.k(iIntValue);
                return 0;
            case 10:
                rk5Var.f409127p = aVar3.k(iIntValue);
                return 0;
            case 11:
                rk5Var.f409128q = aVar3.k(iIntValue);
                return 0;
            case 12:
                rk5Var.f409129r = aVar3.k(iIntValue);
                return 0;
            case 13:
                rk5Var.f409130s = aVar3.g(iIntValue);
                return 0;
            case 14:
                rk5Var.f409131t = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    i70 i70Var3 = new i70();
                    if (bArr3 != null && bArr3.length > 0) {
                        i70Var3.parseFrom(bArr3);
                    }
                    rk5Var.f409132u = i70Var3;
                }
                return 0;
            case 16:
                rk5Var.f409133v = aVar3.k(iIntValue);
                return 0;
            case 17:
                rk5Var.f409134w = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
