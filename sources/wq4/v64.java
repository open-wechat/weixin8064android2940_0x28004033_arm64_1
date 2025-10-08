package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v64 extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public String C;

    /* renamed from: d */
    public int f412285d;

    /* renamed from: e */
    public float f412286e;

    /* renamed from: f */
    public float f412287f;

    /* renamed from: g */
    public String f412288g;

    /* renamed from: i */
    public String f412290i;

    /* renamed from: o */
    public String f412293o;

    /* renamed from: p */
    public String f412294p;

    /* renamed from: r */
    public int f412296r;

    /* renamed from: s */
    public int f412297s;

    /* renamed from: u */
    public String f412299u;

    /* renamed from: v */
    public int f412300v;

    /* renamed from: w */
    public long f412301w;

    /* renamed from: x */
    public boolean f412302x;

    /* renamed from: y */
    public String f412303y;

    /* renamed from: z */
    public String f412304z;

    /* renamed from: h */
    public final LinkedList f412289h = new LinkedList();

    /* renamed from: m */
    public LinkedList f412291m = new LinkedList();

    /* renamed from: n */
    public final LinkedList f412292n = new LinkedList();

    /* renamed from: q */
    public final LinkedList f412295q = new LinkedList();

    /* renamed from: t */
    public int f412298t = 1;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v64)) {
            return false;
        }
        v64 v64Var = (v64) fVar;
        return oy0.f.a(Integer.valueOf(this.f412285d), Integer.valueOf(v64Var.f412285d)) && oy0.f.a(Float.valueOf(this.f412286e), Float.valueOf(v64Var.f412286e)) && oy0.f.a(Float.valueOf(this.f412287f), Float.valueOf(v64Var.f412287f)) && oy0.f.a(this.f412288g, v64Var.f412288g) && oy0.f.a(this.f412289h, v64Var.f412289h) && oy0.f.a(this.f412290i, v64Var.f412290i) && oy0.f.a(this.f412291m, v64Var.f412291m) && oy0.f.a(this.f412292n, v64Var.f412292n) && oy0.f.a(this.f412293o, v64Var.f412293o) && oy0.f.a(this.f412294p, v64Var.f412294p) && oy0.f.a(this.f412295q, v64Var.f412295q) && oy0.f.a(Integer.valueOf(this.f412296r), Integer.valueOf(v64Var.f412296r)) && oy0.f.a(Integer.valueOf(this.f412297s), Integer.valueOf(v64Var.f412297s)) && oy0.f.a(Integer.valueOf(this.f412298t), Integer.valueOf(v64Var.f412298t)) && oy0.f.a(this.f412299u, v64Var.f412299u) && oy0.f.a(Integer.valueOf(this.f412300v), Integer.valueOf(v64Var.f412300v)) && oy0.f.a(Long.valueOf(this.f412301w), Long.valueOf(v64Var.f412301w)) && oy0.f.a(Boolean.valueOf(this.f412302x), Boolean.valueOf(v64Var.f412302x)) && oy0.f.a(this.f412303y, v64Var.f412303y) && oy0.f.a(this.f412304z, v64Var.f412304z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(v64Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(v64Var.B)) && oy0.f.a(this.C, v64Var.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412295q;
        LinkedList linkedList2 = this.f412292n;
        LinkedList linkedList3 = this.f412289h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412285d);
            aVar.d(2, this.f412286e);
            aVar.d(3, this.f412287f);
            String str = this.f412288g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.g(5, 1, linkedList3);
            String str2 = this.f412290i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 1, this.f412291m);
            aVar.g(8, 8, linkedList2);
            String str3 = this.f412293o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f412294p;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            aVar.g(11, 8, linkedList);
            aVar.e(12, this.f412296r);
            aVar.e(13, this.f412297s);
            aVar.e(14, this.f412298t);
            String str5 = this.f412299u;
            if (str5 != null) {
                aVar.j(15, str5);
            }
            aVar.e(16, this.f412300v);
            aVar.h(17, this.f412301w);
            aVar.a(18, this.f412302x);
            String str6 = this.f412303y;
            if (str6 != null) {
                aVar.j(19, str6);
            }
            String str7 = this.f412304z;
            if (str7 != null) {
                aVar.j(20, str7);
            }
            aVar.e(21, this.A);
            aVar.e(22, this.B);
            String str8 = this.C;
            if (str8 != null) {
                aVar.j(23, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412285d) + 0 + gl5.a.d(2, this.f412286e) + gl5.a.d(3, this.f412287f);
            String str9 = this.f412288g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            int iG = iE + gl5.a.g(5, 1, linkedList3);
            String str10 = this.f412290i;
            if (str10 != null) {
                iG += gl5.a.j(6, str10);
            }
            int iG2 = iG + gl5.a.g(7, 1, this.f412291m) + gl5.a.g(8, 8, linkedList2);
            String str11 = this.f412293o;
            if (str11 != null) {
                iG2 += gl5.a.j(9, str11);
            }
            String str12 = this.f412294p;
            if (str12 != null) {
                iG2 += gl5.a.j(10, str12);
            }
            int iG3 = iG2 + gl5.a.g(11, 8, linkedList) + gl5.a.e(12, this.f412296r) + gl5.a.e(13, this.f412297s) + gl5.a.e(14, this.f412298t);
            String str13 = this.f412299u;
            if (str13 != null) {
                iG3 += gl5.a.j(15, str13);
            }
            int iE2 = iG3 + gl5.a.e(16, this.f412300v) + gl5.a.h(17, this.f412301w) + gl5.a.a(18, this.f412302x);
            String str14 = this.f412303y;
            if (str14 != null) {
                iE2 += gl5.a.j(19, str14);
            }
            String str15 = this.f412304z;
            if (str15 != null) {
                iE2 += gl5.a.j(20, str15);
            }
            int iE3 = iE2 + gl5.a.e(21, this.A) + gl5.a.e(22, this.B);
            String str16 = this.C;
            return str16 != null ? iE3 + gl5.a.j(23, str16) : iE3;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            this.f412291m.clear();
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
        v64 v64Var = (v64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                v64Var.f412285d = aVar3.g(iIntValue);
                return 0;
            case 2:
                v64Var.f412286e = aVar3.f(iIntValue);
                return 0;
            case 3:
                v64Var.f412287f = aVar3.f(iIntValue);
                return 0;
            case 4:
                v64Var.f412288g = aVar3.k(iIntValue);
                return 0;
            case 5:
                v64Var.f412289h.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                v64Var.f412290i = aVar3.k(iIntValue);
                return 0;
            case 7:
                v64Var.f412291m.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    w64 w64Var = new w64();
                    if (bArr2 != null && bArr2.length > 0) {
                        w64Var.parseFrom(bArr2);
                    }
                    v64Var.f412292n.add(w64Var);
                }
                return 0;
            case 9:
                v64Var.f412293o = aVar3.k(iIntValue);
                return 0;
            case 10:
                v64Var.f412294p = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    t64 t64Var = new t64();
                    if (bArr3 != null && bArr3.length > 0) {
                        t64Var.parseFrom(bArr3);
                    }
                    v64Var.f412295q.add(t64Var);
                }
                return 0;
            case 12:
                v64Var.f412296r = aVar3.g(iIntValue);
                return 0;
            case 13:
                v64Var.f412297s = aVar3.g(iIntValue);
                return 0;
            case 14:
                v64Var.f412298t = aVar3.g(iIntValue);
                return 0;
            case 15:
                v64Var.f412299u = aVar3.k(iIntValue);
                return 0;
            case 16:
                v64Var.f412300v = aVar3.g(iIntValue);
                return 0;
            case 17:
                v64Var.f412301w = aVar3.i(iIntValue);
                return 0;
            case 18:
                v64Var.f412302x = aVar3.c(iIntValue);
                return 0;
            case 19:
                v64Var.f412303y = aVar3.k(iIntValue);
                return 0;
            case 20:
                v64Var.f412304z = aVar3.k(iIntValue);
                return 0;
            case 21:
                v64Var.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                v64Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                v64Var.C = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
