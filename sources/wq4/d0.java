package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d0 extends yf5 {
    public String B;
    public int C;
    public long D;
    public String E;
    public String F;
    public a G;
    public String H;

    /* renamed from: J */
    public fl4 f396913J;

    /* renamed from: f */
    public String f396916f;

    /* renamed from: g */
    public String f396917g;

    /* renamed from: h */
    public int f396918h;

    /* renamed from: i */
    public String f396919i;

    /* renamed from: m */
    public long f396920m;

    /* renamed from: n */
    public int f396921n;

    /* renamed from: o */
    public long f396922o;

    /* renamed from: p */
    public int f396923p;

    /* renamed from: q */
    public int f396924q;

    /* renamed from: r */
    public int f396925r;

    /* renamed from: s */
    public int f396926s;

    /* renamed from: t */
    public int f396927t;

    /* renamed from: u */
    public int f396928u;

    /* renamed from: v */
    public long f396929v;

    /* renamed from: w */
    public long f396930w;

    /* renamed from: x */
    public long f396931x;

    /* renamed from: y */
    public int f396932y;

    /* renamed from: z */
    public String f396933z;

    /* renamed from: d */
    public int f396914d = 268513600;

    /* renamed from: e */
    public String f396915e = "\u8bf7\u6c42\u4e0d\u6210\u529f\uff0c\u8bf7\u7a0d\u5019\u518d\u8bd5";
    public final LinkedList A = new LinkedList();
    public final LinkedList I = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) fVar;
        return oy0.f.a(this.BaseResponse, d0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f396914d), Integer.valueOf(d0Var.f396914d)) && oy0.f.a(this.f396915e, d0Var.f396915e) && oy0.f.a(this.f396916f, d0Var.f396916f) && oy0.f.a(this.f396917g, d0Var.f396917g) && oy0.f.a(Integer.valueOf(this.f396918h), Integer.valueOf(d0Var.f396918h)) && oy0.f.a(this.f396919i, d0Var.f396919i) && oy0.f.a(Long.valueOf(this.f396920m), Long.valueOf(d0Var.f396920m)) && oy0.f.a(Integer.valueOf(this.f396921n), Integer.valueOf(d0Var.f396921n)) && oy0.f.a(Long.valueOf(this.f396922o), Long.valueOf(d0Var.f396922o)) && oy0.f.a(Integer.valueOf(this.f396923p), Integer.valueOf(d0Var.f396923p)) && oy0.f.a(Integer.valueOf(this.f396924q), Integer.valueOf(d0Var.f396924q)) && oy0.f.a(Integer.valueOf(this.f396925r), Integer.valueOf(d0Var.f396925r)) && oy0.f.a(Integer.valueOf(this.f396926s), Integer.valueOf(d0Var.f396926s)) && oy0.f.a(Integer.valueOf(this.f396927t), Integer.valueOf(d0Var.f396927t)) && oy0.f.a(Integer.valueOf(this.f396928u), Integer.valueOf(d0Var.f396928u)) && oy0.f.a(Long.valueOf(this.f396929v), Long.valueOf(d0Var.f396929v)) && oy0.f.a(Long.valueOf(this.f396930w), Long.valueOf(d0Var.f396930w)) && oy0.f.a(Long.valueOf(this.f396931x), Long.valueOf(d0Var.f396931x)) && oy0.f.a(Integer.valueOf(this.f396932y), Integer.valueOf(d0Var.f396932y)) && oy0.f.a(this.f396933z, d0Var.f396933z) && oy0.f.a(this.A, d0Var.A) && oy0.f.a(this.B, d0Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(d0Var.C)) && oy0.f.a(Long.valueOf(this.D), Long.valueOf(d0Var.D)) && oy0.f.a(this.E, d0Var.E) && oy0.f.a(this.F, d0Var.F) && oy0.f.a(this.G, d0Var.G) && oy0.f.a(this.H, d0Var.H) && oy0.f.a(this.I, d0Var.I) && oy0.f.a(this.f396913J, d0Var.f396913J);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.I;
        LinkedList linkedList2 = this.A;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f396914d);
            String str = this.f396915e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f396916f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396917g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f396918h);
            String str4 = this.f396919i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.h(8, this.f396920m);
            aVar.e(9, this.f396921n);
            aVar.h(10, this.f396922o);
            aVar.e(11, this.f396923p);
            aVar.e(12, this.f396924q);
            aVar.e(13, this.f396925r);
            aVar.e(14, this.f396926s);
            aVar.e(15, this.f396927t);
            aVar.e(16, this.f396928u);
            aVar.h(17, this.f396929v);
            aVar.h(18, this.f396930w);
            aVar.h(19, this.f396931x);
            aVar.e(20, this.f396932y);
            String str5 = this.f396933z;
            if (str5 != null) {
                aVar.j(21, str5);
            }
            aVar.g(22, 8, linkedList2);
            String str6 = this.B;
            if (str6 != null) {
                aVar.j(23, str6);
            }
            aVar.e(24, this.C);
            aVar.h(25, this.D);
            String str7 = this.E;
            if (str7 != null) {
                aVar.j(26, str7);
            }
            String str8 = this.F;
            if (str8 != null) {
                aVar.j(27, str8);
            }
            a aVar2 = this.G;
            if (aVar2 != null) {
                aVar.i(28, aVar2.computeSize());
                this.G.writeFields(aVar);
            }
            String str9 = this.H;
            if (str9 != null) {
                aVar.j(29, str9);
            }
            aVar.g(30, 8, linkedList);
            fl4 fl4Var = this.f396913J;
            if (fl4Var != null) {
                aVar.i(31, fl4Var.computeSize());
                this.f396913J.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f396914d);
            String str10 = this.f396915e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            String str11 = this.f396916f;
            if (str11 != null) {
                i17 += gl5.a.j(4, str11);
            }
            String str12 = this.f396917g;
            if (str12 != null) {
                i17 += gl5.a.j(5, str12);
            }
            int iE = i17 + gl5.a.e(6, this.f396918h);
            String str13 = this.f396919i;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            int iH = iE + gl5.a.h(8, this.f396920m) + gl5.a.e(9, this.f396921n) + gl5.a.h(10, this.f396922o) + gl5.a.e(11, this.f396923p) + gl5.a.e(12, this.f396924q) + gl5.a.e(13, this.f396925r) + gl5.a.e(14, this.f396926s) + gl5.a.e(15, this.f396927t) + gl5.a.e(16, this.f396928u) + gl5.a.h(17, this.f396929v) + gl5.a.h(18, this.f396930w) + gl5.a.h(19, this.f396931x) + gl5.a.e(20, this.f396932y);
            String str14 = this.f396933z;
            if (str14 != null) {
                iH += gl5.a.j(21, str14);
            }
            int iG = iH + gl5.a.g(22, 8, linkedList2);
            String str15 = this.B;
            if (str15 != null) {
                iG += gl5.a.j(23, str15);
            }
            int iE2 = iG + gl5.a.e(24, this.C) + gl5.a.h(25, this.D);
            String str16 = this.E;
            if (str16 != null) {
                iE2 += gl5.a.j(26, str16);
            }
            String str17 = this.F;
            if (str17 != null) {
                iE2 += gl5.a.j(27, str17);
            }
            a aVar3 = this.G;
            if (aVar3 != null) {
                iE2 += gl5.a.i(28, aVar3.computeSize());
            }
            String str18 = this.H;
            if (str18 != null) {
                iE2 += gl5.a.j(29, str18);
            }
            int iG2 = iE2 + gl5.a.g(30, 8, linkedList);
            fl4 fl4Var2 = this.f396913J;
            return fl4Var2 != null ? iG2 + gl5.a.i(31, fl4Var2.computeSize()) : iG2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar4 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        d0 d0Var = (d0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    d0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                d0Var.f396914d = aVar5.g(iIntValue);
                return 0;
            case 3:
                d0Var.f396915e = aVar5.k(iIntValue);
                return 0;
            case 4:
                d0Var.f396916f = aVar5.k(iIntValue);
                return 0;
            case 5:
                d0Var.f396917g = aVar5.k(iIntValue);
                return 0;
            case 6:
                d0Var.f396918h = aVar5.g(iIntValue);
                return 0;
            case 7:
                d0Var.f396919i = aVar5.k(iIntValue);
                return 0;
            case 8:
                d0Var.f396920m = aVar5.i(iIntValue);
                return 0;
            case 9:
                d0Var.f396921n = aVar5.g(iIntValue);
                return 0;
            case 10:
                d0Var.f396922o = aVar5.i(iIntValue);
                return 0;
            case 11:
                d0Var.f396923p = aVar5.g(iIntValue);
                return 0;
            case 12:
                d0Var.f396924q = aVar5.g(iIntValue);
                return 0;
            case 13:
                d0Var.f396925r = aVar5.g(iIntValue);
                return 0;
            case 14:
                d0Var.f396926s = aVar5.g(iIntValue);
                return 0;
            case 15:
                d0Var.f396927t = aVar5.g(iIntValue);
                return 0;
            case 16:
                d0Var.f396928u = aVar5.g(iIntValue);
                return 0;
            case 17:
                d0Var.f396929v = aVar5.i(iIntValue);
                return 0;
            case 18:
                d0Var.f396930w = aVar5.i(iIntValue);
                return 0;
            case 19:
                d0Var.f396931x = aVar5.i(iIntValue);
                return 0;
            case 20:
                d0Var.f396932y = aVar5.g(iIntValue);
                return 0;
            case 21:
                d0Var.f396933z = aVar5.k(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    a0 a0Var = new a0();
                    if (bArr3 != null && bArr3.length > 0) {
                        a0Var.parseFrom(bArr3);
                    }
                    d0Var.A.add(a0Var);
                }
                return 0;
            case 23:
                d0Var.B = aVar5.k(iIntValue);
                return 0;
            case 24:
                d0Var.C = aVar5.g(iIntValue);
                return 0;
            case 25:
                d0Var.D = aVar5.i(iIntValue);
                return 0;
            case 26:
                d0Var.E = aVar5.k(iIntValue);
                return 0;
            case 27:
                d0Var.F = aVar5.k(iIntValue);
                return 0;
            case 28:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    a aVar6 = new a();
                    if (bArr4 != null && bArr4.length > 0) {
                        aVar6.parseFrom(bArr4);
                    }
                    d0Var.G = aVar6;
                }
                return 0;
            case 29:
                d0Var.H = aVar5.k(iIntValue);
                return 0;
            case 30:
                LinkedList linkedListJ4 = aVar5.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    h0 h0Var = new h0();
                    if (bArr5 != null && bArr5.length > 0) {
                        h0Var.parseFrom(bArr5);
                    }
                    d0Var.I.add(h0Var);
                }
                return 0;
            case 31:
                LinkedList linkedListJ5 = aVar5.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    fl4 fl4Var3 = new fl4();
                    if (bArr6 != null && bArr6.length > 0) {
                        fl4Var3.parseFrom(bArr6);
                    }
                    d0Var.f396913J = fl4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
