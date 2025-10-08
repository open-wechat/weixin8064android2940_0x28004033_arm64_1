package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class f54 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public int C;
    public String D;

    /* renamed from: d */
    public boolean f398785d;

    /* renamed from: e */
    public boolean f398786e;

    /* renamed from: f */
    public int f398787f;

    /* renamed from: g */
    public int f398788g;

    /* renamed from: h */
    public int f398789h;

    /* renamed from: i */
    public int f398790i;

    /* renamed from: m */
    public int f398791m;

    /* renamed from: n */
    public int f398792n;

    /* renamed from: p */
    public long f398794p;

    /* renamed from: s */
    public int f398797s;

    /* renamed from: t */
    public String f398798t;

    /* renamed from: u */
    public String f398799u;

    /* renamed from: v */
    public String f398800v;

    /* renamed from: w */
    public String f398801w;

    /* renamed from: x */
    public String f398802x;

    /* renamed from: y */
    public String f398803y;

    /* renamed from: z */
    public String f398804z;

    /* renamed from: o */
    public final LinkedList f398793o = new LinkedList();

    /* renamed from: q */
    public final LinkedList f398795q = new LinkedList();

    /* renamed from: r */
    public final LinkedList f398796r = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f54)) {
            return false;
        }
        f54 f54Var = (f54) fVar;
        return oy0.f.a(Boolean.valueOf(this.f398785d), Boolean.valueOf(f54Var.f398785d)) && oy0.f.a(Boolean.valueOf(this.f398786e), Boolean.valueOf(f54Var.f398786e)) && oy0.f.a(Integer.valueOf(this.f398787f), Integer.valueOf(f54Var.f398787f)) && oy0.f.a(Integer.valueOf(this.f398788g), Integer.valueOf(f54Var.f398788g)) && oy0.f.a(Integer.valueOf(this.f398789h), Integer.valueOf(f54Var.f398789h)) && oy0.f.a(Integer.valueOf(this.f398790i), Integer.valueOf(f54Var.f398790i)) && oy0.f.a(Integer.valueOf(this.f398791m), Integer.valueOf(f54Var.f398791m)) && oy0.f.a(Integer.valueOf(this.f398792n), Integer.valueOf(f54Var.f398792n)) && oy0.f.a(this.f398793o, f54Var.f398793o) && oy0.f.a(Long.valueOf(this.f398794p), Long.valueOf(f54Var.f398794p)) && oy0.f.a(this.f398795q, f54Var.f398795q) && oy0.f.a(this.f398796r, f54Var.f398796r) && oy0.f.a(Integer.valueOf(this.f398797s), Integer.valueOf(f54Var.f398797s)) && oy0.f.a(this.f398798t, f54Var.f398798t) && oy0.f.a(this.f398799u, f54Var.f398799u) && oy0.f.a(this.f398800v, f54Var.f398800v) && oy0.f.a(this.f398801w, f54Var.f398801w) && oy0.f.a(this.f398802x, f54Var.f398802x) && oy0.f.a(this.f398803y, f54Var.f398803y) && oy0.f.a(this.f398804z, f54Var.f398804z) && oy0.f.a(this.A, f54Var.A) && oy0.f.a(this.B, f54Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(f54Var.C)) && oy0.f.a(this.D, f54Var.D);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398796r;
        LinkedList linkedList2 = this.f398795q;
        LinkedList linkedList3 = this.f398793o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(2, this.f398785d);
            aVar.a(8, this.f398786e);
            aVar.e(3, this.f398787f);
            aVar.e(4, this.f398788g);
            aVar.e(5, this.f398789h);
            aVar.e(6, this.f398790i);
            aVar.e(7, this.f398791m);
            aVar.e(9, this.f398792n);
            aVar.g(10, 8, linkedList3);
            aVar.h(12, this.f398794p);
            aVar.g(14, 8, linkedList2);
            aVar.g(13, 8, linkedList);
            aVar.e(103, this.f398797s);
            String str = this.f398798t;
            if (str != null) {
                aVar.j(101, str);
            }
            String str2 = this.f398799u;
            if (str2 != null) {
                aVar.j(102, str2);
            }
            String str3 = this.f398800v;
            if (str3 != null) {
                aVar.j(104, str3);
            }
            String str4 = this.f398801w;
            if (str4 != null) {
                aVar.j(105, str4);
            }
            String str5 = this.f398802x;
            if (str5 != null) {
                aVar.j(201, str5);
            }
            String str6 = this.f398803y;
            if (str6 != null) {
                aVar.j(203, str6);
            }
            String str7 = this.f398804z;
            if (str7 != null) {
                aVar.j(204, str7);
            }
            String str8 = this.A;
            if (str8 != null) {
                aVar.j(205, str8);
            }
            String str9 = this.B;
            if (str9 != null) {
                aVar.j(206, str9);
            }
            aVar.e(301, this.C);
            String str10 = this.D;
            if (str10 != null) {
                aVar.j(302, str10);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(2, this.f398785d) + 0 + gl5.a.a(8, this.f398786e) + gl5.a.e(3, this.f398787f) + gl5.a.e(4, this.f398788g) + gl5.a.e(5, this.f398789h) + gl5.a.e(6, this.f398790i) + gl5.a.e(7, this.f398791m) + gl5.a.e(9, this.f398792n) + gl5.a.g(10, 8, linkedList3) + gl5.a.h(12, this.f398794p) + gl5.a.g(14, 8, linkedList2) + gl5.a.g(13, 8, linkedList) + gl5.a.e(103, this.f398797s);
            String str11 = this.f398798t;
            if (str11 != null) {
                iA += gl5.a.j(101, str11);
            }
            String str12 = this.f398799u;
            if (str12 != null) {
                iA += gl5.a.j(102, str12);
            }
            String str13 = this.f398800v;
            if (str13 != null) {
                iA += gl5.a.j(104, str13);
            }
            String str14 = this.f398801w;
            if (str14 != null) {
                iA += gl5.a.j(105, str14);
            }
            String str15 = this.f398802x;
            if (str15 != null) {
                iA += gl5.a.j(201, str15);
            }
            String str16 = this.f398803y;
            if (str16 != null) {
                iA += gl5.a.j(203, str16);
            }
            String str17 = this.f398804z;
            if (str17 != null) {
                iA += gl5.a.j(204, str17);
            }
            String str18 = this.A;
            if (str18 != null) {
                iA += gl5.a.j(205, str18);
            }
            String str19 = this.B;
            if (str19 != null) {
                iA += gl5.a.j(206, str19);
            }
            int iE = iA + gl5.a.e(301, this.C);
            String str20 = this.D;
            return str20 != null ? iE + gl5.a.j(302, str20) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        f54 f54Var = (f54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 201) {
            f54Var.f398802x = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 301) {
            f54Var.C = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 302) {
            f54Var.D = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 2:
                f54Var.f398785d = aVar3.c(iIntValue);
                return 0;
            case 3:
                f54Var.f398787f = aVar3.g(iIntValue);
                return 0;
            case 4:
                f54Var.f398788g = aVar3.g(iIntValue);
                return 0;
            case 5:
                f54Var.f398789h = aVar3.g(iIntValue);
                return 0;
            case 6:
                f54Var.f398790i = aVar3.g(iIntValue);
                return 0;
            case 7:
                f54Var.f398791m = aVar3.g(iIntValue);
                return 0;
            case 8:
                f54Var.f398786e = aVar3.c(iIntValue);
                return 0;
            case 9:
                f54Var.f398792n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    c64 c64Var = new c64();
                    if (bArr2 != null && bArr2.length > 0) {
                        c64Var.parseFrom(bArr2);
                    }
                    f54Var.f398793o.add(c64Var);
                }
                return 0;
            default:
                switch (iIntValue) {
                    case 12:
                        f54Var.f398794p = aVar3.i(iIntValue);
                        return 0;
                    case 13:
                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                        int size2 = linkedListJ2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                            q54 q54Var = new q54();
                            if (bArr3 != null && bArr3.length > 0) {
                                q54Var.parseFrom(bArr3);
                            }
                            f54Var.f398796r.add(q54Var);
                        }
                        return 0;
                    case 14:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                            c64 c64Var2 = new c64();
                            if (bArr4 != null && bArr4.length > 0) {
                                c64Var2.parseFrom(bArr4);
                            }
                            f54Var.f398795q.add(c64Var2);
                        }
                        return 0;
                    default:
                        switch (iIntValue) {
                            case 101:
                                f54Var.f398798t = aVar3.k(iIntValue);
                                return 0;
                            case 102:
                                f54Var.f398799u = aVar3.k(iIntValue);
                                return 0;
                            case 103:
                                f54Var.f398797s = aVar3.g(iIntValue);
                                return 0;
                            case 104:
                                f54Var.f398800v = aVar3.k(iIntValue);
                                return 0;
                            case 105:
                                f54Var.f398801w = aVar3.k(iIntValue);
                                return 0;
                            default:
                                switch (iIntValue) {
                                    case 203:
                                        f54Var.f398803y = aVar3.k(iIntValue);
                                        return 0;
                                    case 204:
                                        f54Var.f398804z = aVar3.k(iIntValue);
                                        return 0;
                                    case 205:
                                        f54Var.A = aVar3.k(iIntValue);
                                        return 0;
                                    case 206:
                                        f54Var.B = aVar3.k(iIntValue);
                                        return 0;
                                    default:
                                        return -1;
                                }
                        }
                }
        }
    }
}
