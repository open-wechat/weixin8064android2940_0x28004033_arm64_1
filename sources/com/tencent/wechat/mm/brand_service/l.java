package com.tencent.wechat.mm.brand_service;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l extends com.tencent.mm.protobuf.f {
    public h1 A;
    public int B;
    public String C;
    public String D;
    public int E;
    public o F;
    public int G;
    public int H;
    public String I;

    /* renamed from: J */
    public int f203885J;
    public int K;
    public boolean L;
    public boolean M;

    /* renamed from: d */
    public String f203886d;

    /* renamed from: f */
    public int f203888f;

    /* renamed from: g */
    public int f203889g;

    /* renamed from: h */
    public long f203890h;

    /* renamed from: i */
    public int f203891i;

    /* renamed from: m */
    public String f203892m;

    /* renamed from: n */
    public int f203893n;

    /* renamed from: o */
    public String f203894o;

    /* renamed from: p */
    public String f203895p;

    /* renamed from: q */
    public String f203896q;

    /* renamed from: r */
    public int f203897r;

    /* renamed from: t */
    public int f203899t;

    /* renamed from: u */
    public String f203900u;

    /* renamed from: v */
    public String f203901v;

    /* renamed from: w */
    public String f203902w;

    /* renamed from: x */
    public a1 f203903x;

    /* renamed from: y */
    public int f203904y;

    /* renamed from: z */
    public int f203905z;

    /* renamed from: e */
    public final LinkedList f203887e = new LinkedList();

    /* renamed from: s */
    public final LinkedList f203898s = new LinkedList();

    static {
        new l();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public l parseFrom(byte[] bArr) {
        return (l) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(this.f203886d, lVar.f203886d) && oy0.f.a(this.f203887e, lVar.f203887e) && oy0.f.a(Integer.valueOf(this.f203888f), Integer.valueOf(lVar.f203888f)) && oy0.f.a(Integer.valueOf(this.f203889g), Integer.valueOf(lVar.f203889g)) && oy0.f.a(Long.valueOf(this.f203890h), Long.valueOf(lVar.f203890h)) && oy0.f.a(Integer.valueOf(this.f203891i), Integer.valueOf(lVar.f203891i)) && oy0.f.a(this.f203892m, lVar.f203892m) && oy0.f.a(Integer.valueOf(this.f203893n), Integer.valueOf(lVar.f203893n)) && oy0.f.a(this.f203894o, lVar.f203894o) && oy0.f.a(this.f203895p, lVar.f203895p) && oy0.f.a(this.f203896q, lVar.f203896q) && oy0.f.a(Integer.valueOf(this.f203897r), Integer.valueOf(lVar.f203897r)) && oy0.f.a(this.f203898s, lVar.f203898s) && oy0.f.a(Integer.valueOf(this.f203899t), Integer.valueOf(lVar.f203899t)) && oy0.f.a(this.f203900u, lVar.f203900u) && oy0.f.a(this.f203901v, lVar.f203901v) && oy0.f.a(this.f203902w, lVar.f203902w) && oy0.f.a(this.f203903x, lVar.f203903x) && oy0.f.a(Integer.valueOf(this.f203904y), Integer.valueOf(lVar.f203904y)) && oy0.f.a(Integer.valueOf(this.f203905z), Integer.valueOf(lVar.f203905z)) && oy0.f.a(this.A, lVar.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(lVar.B)) && oy0.f.a(this.C, lVar.C) && oy0.f.a(this.D, lVar.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(lVar.E)) && oy0.f.a(this.F, lVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(lVar.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(lVar.H)) && oy0.f.a(this.I, lVar.I) && oy0.f.a(Integer.valueOf(this.f203885J), Integer.valueOf(lVar.f203885J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(lVar.K)) && oy0.f.a(Boolean.valueOf(this.L), Boolean.valueOf(lVar.L)) && oy0.f.a(Boolean.valueOf(this.M), Boolean.valueOf(lVar.M));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203898s;
        LinkedList linkedList2 = this.f203887e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203886d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList2);
            aVar.e(3, this.f203888f);
            aVar.e(4, this.f203889g);
            aVar.h(5, this.f203890h);
            aVar.e(6, this.f203891i);
            String str2 = this.f203892m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f203893n);
            String str3 = this.f203894o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f203895p;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            String str5 = this.f203896q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            aVar.e(12, this.f203897r);
            aVar.g(13, 1, linkedList);
            aVar.e(14, this.f203899t);
            String str6 = this.f203900u;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            String str7 = this.f203901v;
            if (str7 != null) {
                aVar.j(16, str7);
            }
            String str8 = this.f203902w;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            a1 a1Var = this.f203903x;
            if (a1Var != null) {
                aVar.i(28, a1Var.computeSize());
                this.f203903x.writeFields(aVar);
            }
            aVar.e(29, this.f203904y);
            aVar.e(30, this.f203905z);
            h1 h1Var = this.A;
            if (h1Var != null) {
                aVar.i(31, h1Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.e(32, this.B);
            String str9 = this.C;
            if (str9 != null) {
                aVar.j(33, str9);
            }
            String str10 = this.D;
            if (str10 != null) {
                aVar.j(34, str10);
            }
            aVar.e(35, this.E);
            o oVar = this.F;
            if (oVar != null) {
                aVar.i(36, oVar.computeSize());
                this.F.writeFields(aVar);
            }
            aVar.e(37, this.G);
            aVar.e(38, this.H);
            String str11 = this.I;
            if (str11 != null) {
                aVar.j(39, str11);
            }
            aVar.e(40, this.f203885J);
            aVar.e(41, this.K);
            aVar.a(42, this.L);
            aVar.a(43, this.M);
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f203886d;
            int iJ = (str12 != null ? gl5.a.j(1, str12) + 0 : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.e(3, this.f203888f) + gl5.a.e(4, this.f203889g) + gl5.a.h(5, this.f203890h) + gl5.a.e(6, this.f203891i);
            String str13 = this.f203892m;
            if (str13 != null) {
                iJ += gl5.a.j(7, str13);
            }
            int iE = iJ + gl5.a.e(8, this.f203893n);
            String str14 = this.f203894o;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            String str15 = this.f203895p;
            if (str15 != null) {
                iE += gl5.a.j(10, str15);
            }
            String str16 = this.f203896q;
            if (str16 != null) {
                iE += gl5.a.j(11, str16);
            }
            int iE2 = iE + gl5.a.e(12, this.f203897r) + gl5.a.g(13, 1, linkedList) + gl5.a.e(14, this.f203899t);
            String str17 = this.f203900u;
            if (str17 != null) {
                iE2 += gl5.a.j(15, str17);
            }
            String str18 = this.f203901v;
            if (str18 != null) {
                iE2 += gl5.a.j(16, str18);
            }
            String str19 = this.f203902w;
            if (str19 != null) {
                iE2 += gl5.a.j(17, str19);
            }
            a1 a1Var2 = this.f203903x;
            if (a1Var2 != null) {
                iE2 += gl5.a.i(28, a1Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(29, this.f203904y) + gl5.a.e(30, this.f203905z);
            h1 h1Var2 = this.A;
            if (h1Var2 != null) {
                iE3 += gl5.a.i(31, h1Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(32, this.B);
            String str20 = this.C;
            if (str20 != null) {
                iE4 += gl5.a.j(33, str20);
            }
            String str21 = this.D;
            if (str21 != null) {
                iE4 += gl5.a.j(34, str21);
            }
            int iE5 = iE4 + gl5.a.e(35, this.E);
            o oVar2 = this.F;
            if (oVar2 != null) {
                iE5 += gl5.a.i(36, oVar2.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(37, this.G) + gl5.a.e(38, this.H);
            String str22 = this.I;
            if (str22 != null) {
                iE6 += gl5.a.j(39, str22);
            }
            return iE6 + gl5.a.e(40, this.f203885J) + gl5.a.e(41, this.K) + gl5.a.a(42, this.L) + gl5.a.a(43, this.M);
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f203886d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    m mVar = new m();
                    if (bArr != null && bArr.length > 0) {
                        mVar.parseFrom(bArr);
                    }
                    linkedList2.add(mVar);
                }
                return 0;
            case 3:
                this.f203888f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203889g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f203890h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f203891i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203892m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203893n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203894o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203895p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203896q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f203897r = aVar3.g(iIntValue);
                return 0;
            case 13:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 14:
                this.f203899t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f203900u = aVar3.k(iIntValue);
                return 0;
            case 16:
                this.f203901v = aVar3.k(iIntValue);
                return 0;
            case 17:
                this.f203902w = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 28:
                        LinkedList linkedListJ2 = aVar3.j(iIntValue);
                        int size2 = linkedListJ2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                            a1 a1Var3 = new a1();
                            if (bArr2 != null && bArr2.length > 0) {
                                a1Var3.parseFrom(bArr2);
                            }
                            this.f203903x = a1Var3;
                        }
                        return 0;
                    case 29:
                        this.f203904y = aVar3.g(iIntValue);
                        return 0;
                    case 30:
                        this.f203905z = aVar3.g(iIntValue);
                        return 0;
                    case 31:
                        LinkedList linkedListJ3 = aVar3.j(iIntValue);
                        int size3 = linkedListJ3.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                            h1 h1Var3 = new h1();
                            if (bArr3 != null && bArr3.length > 0) {
                                h1Var3.parseFrom(bArr3);
                            }
                            this.A = h1Var3;
                        }
                        return 0;
                    case 32:
                        this.B = aVar3.g(iIntValue);
                        return 0;
                    case 33:
                        this.C = aVar3.k(iIntValue);
                        return 0;
                    case 34:
                        this.D = aVar3.k(iIntValue);
                        return 0;
                    case 35:
                        this.E = aVar3.g(iIntValue);
                        return 0;
                    case 36:
                        LinkedList linkedListJ4 = aVar3.j(iIntValue);
                        int size4 = linkedListJ4.size();
                        for (int i26 = 0; i26 < size4; i26++) {
                            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                            o oVar3 = new o();
                            if (bArr4 != null && bArr4.length > 0) {
                                oVar3.parseFrom(bArr4);
                            }
                            this.F = oVar3;
                        }
                        return 0;
                    case 37:
                        this.G = aVar3.g(iIntValue);
                        return 0;
                    case 38:
                        this.H = aVar3.g(iIntValue);
                        return 0;
                    case 39:
                        this.I = aVar3.k(iIntValue);
                        return 0;
                    case 40:
                        this.f203885J = aVar3.g(iIntValue);
                        return 0;
                    case 41:
                        this.K = aVar3.g(iIntValue);
                        return 0;
                    case 42:
                        this.L = aVar3.c(iIntValue);
                        return 0;
                    case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                        this.M = aVar3.c(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
