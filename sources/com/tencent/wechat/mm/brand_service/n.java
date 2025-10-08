package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public String C;
    public int D;
    public q0 E;
    public String F;
    public String G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203942J;
    public com.tencent.mm.protobuf.g K;
    public String M;
    public int N;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203943d;

    /* renamed from: e, reason: collision with root package name */
    public String f203944e;

    /* renamed from: f, reason: collision with root package name */
    public String f203945f;

    /* renamed from: g, reason: collision with root package name */
    public String f203946g;

    /* renamed from: h, reason: collision with root package name */
    public String f203947h;

    /* renamed from: i, reason: collision with root package name */
    public String f203948i;

    /* renamed from: m, reason: collision with root package name */
    public int f203949m;

    /* renamed from: n, reason: collision with root package name */
    public String f203950n;

    /* renamed from: o, reason: collision with root package name */
    public int f203951o;

    /* renamed from: p, reason: collision with root package name */
    public int f203952p;

    /* renamed from: q, reason: collision with root package name */
    public int f203953q;

    /* renamed from: r, reason: collision with root package name */
    public int f203954r;

    /* renamed from: t, reason: collision with root package name */
    public int f203956t;

    /* renamed from: u, reason: collision with root package name */
    public int f203957u;

    /* renamed from: v, reason: collision with root package name */
    public int f203958v;

    /* renamed from: w, reason: collision with root package name */
    public int f203959w;

    /* renamed from: x, reason: collision with root package name */
    public int f203960x;

    /* renamed from: y, reason: collision with root package name */
    public int f203961y;

    /* renamed from: z, reason: collision with root package name */
    public String f203962z;

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f203955s = new LinkedList();
    public final LinkedList L = new LinkedList();
    public final LinkedList P = new LinkedList();

    static {
        new n();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n parseFrom(byte[] bArr) {
        return (n) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(this.f203943d, nVar.f203943d) && oy0.f.a(this.f203944e, nVar.f203944e) && oy0.f.a(this.f203945f, nVar.f203945f) && oy0.f.a(this.f203946g, nVar.f203946g) && oy0.f.a(this.f203947h, nVar.f203947h) && oy0.f.a(this.f203948i, nVar.f203948i) && oy0.f.a(Integer.valueOf(this.f203949m), Integer.valueOf(nVar.f203949m)) && oy0.f.a(this.f203950n, nVar.f203950n) && oy0.f.a(Integer.valueOf(this.f203951o), Integer.valueOf(nVar.f203951o)) && oy0.f.a(Integer.valueOf(this.f203952p), Integer.valueOf(nVar.f203952p)) && oy0.f.a(Integer.valueOf(this.f203953q), Integer.valueOf(nVar.f203953q)) && oy0.f.a(Integer.valueOf(this.f203954r), Integer.valueOf(nVar.f203954r)) && oy0.f.a(this.f203955s, nVar.f203955s) && oy0.f.a(Integer.valueOf(this.f203956t), Integer.valueOf(nVar.f203956t)) && oy0.f.a(Integer.valueOf(this.f203957u), Integer.valueOf(nVar.f203957u)) && oy0.f.a(Integer.valueOf(this.f203958v), Integer.valueOf(nVar.f203958v)) && oy0.f.a(Integer.valueOf(this.f203959w), Integer.valueOf(nVar.f203959w)) && oy0.f.a(Integer.valueOf(this.f203960x), Integer.valueOf(nVar.f203960x)) && oy0.f.a(Integer.valueOf(this.f203961y), Integer.valueOf(nVar.f203961y)) && oy0.f.a(this.f203962z, nVar.f203962z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(nVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(nVar.B)) && oy0.f.a(this.C, nVar.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(nVar.D)) && oy0.f.a(this.E, nVar.E) && oy0.f.a(this.F, nVar.F) && oy0.f.a(this.G, nVar.G) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(nVar.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(nVar.I)) && oy0.f.a(this.f203942J, nVar.f203942J) && oy0.f.a(this.K, nVar.K) && oy0.f.a(this.L, nVar.L) && oy0.f.a(this.M, nVar.M) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(nVar.N)) && oy0.f.a(this.P, nVar.P);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.P;
        LinkedList linkedList2 = this.L;
        LinkedList linkedList3 = this.f203955s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f203943d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            String str = this.f203944e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f203945f;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f203946g;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f203947h;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f203948i;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            aVar.e(11, this.f203949m);
            String str6 = this.f203950n;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            aVar.e(16, this.f203951o);
            aVar.e(17, this.f203952p);
            aVar.e(18, this.f203953q);
            aVar.e(19, this.f203954r);
            aVar.g(20, 1, linkedList3);
            aVar.e(21, this.f203956t);
            aVar.e(22, this.f203957u);
            aVar.e(23, this.f203958v);
            aVar.e(24, this.f203959w);
            aVar.e(25, this.f203960x);
            aVar.e(26, this.f203961y);
            String str7 = this.f203962z;
            if (str7 != null) {
                aVar.j(27, str7);
            }
            aVar.e(28, this.A);
            aVar.e(29, this.B);
            String str8 = this.C;
            if (str8 != null) {
                aVar.j(30, str8);
            }
            aVar.e(31, this.D);
            q0 q0Var = this.E;
            if (q0Var != null) {
                aVar.i(32, q0Var.computeSize());
                this.E.writeFields(aVar);
            }
            String str9 = this.F;
            if (str9 != null) {
                aVar.j(33, str9);
            }
            String str10 = this.G;
            if (str10 != null) {
                aVar.j(34, str10);
            }
            aVar.e(35, this.H);
            aVar.e(36, this.I);
            com.tencent.mm.protobuf.g gVar2 = this.f203942J;
            if (gVar2 != null) {
                aVar.b(37, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.K;
            if (gVar3 != null) {
                aVar.b(38, gVar3);
            }
            aVar.g(39, 1, linkedList2);
            String str11 = this.M;
            if (str11 != null) {
                aVar.j(40, str11);
            }
            aVar.e(41, this.N);
            aVar.g(43, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar4 = this.f203943d;
            int iB = gVar4 != null ? gl5.a.b(1, gVar4) + 0 : 0;
            String str12 = this.f203944e;
            if (str12 != null) {
                iB += gl5.a.j(3, str12);
            }
            String str13 = this.f203945f;
            if (str13 != null) {
                iB += gl5.a.j(6, str13);
            }
            String str14 = this.f203946g;
            if (str14 != null) {
                iB += gl5.a.j(8, str14);
            }
            String str15 = this.f203947h;
            if (str15 != null) {
                iB += gl5.a.j(9, str15);
            }
            String str16 = this.f203948i;
            if (str16 != null) {
                iB += gl5.a.j(10, str16);
            }
            int iE = iB + gl5.a.e(11, this.f203949m);
            String str17 = this.f203950n;
            if (str17 != null) {
                iE += gl5.a.j(15, str17);
            }
            int iE2 = iE + gl5.a.e(16, this.f203951o) + gl5.a.e(17, this.f203952p) + gl5.a.e(18, this.f203953q) + gl5.a.e(19, this.f203954r) + gl5.a.g(20, 1, linkedList3) + gl5.a.e(21, this.f203956t) + gl5.a.e(22, this.f203957u) + gl5.a.e(23, this.f203958v) + gl5.a.e(24, this.f203959w) + gl5.a.e(25, this.f203960x) + gl5.a.e(26, this.f203961y);
            String str18 = this.f203962z;
            if (str18 != null) {
                iE2 += gl5.a.j(27, str18);
            }
            int iE3 = iE2 + gl5.a.e(28, this.A) + gl5.a.e(29, this.B);
            String str19 = this.C;
            if (str19 != null) {
                iE3 += gl5.a.j(30, str19);
            }
            int iE4 = iE3 + gl5.a.e(31, this.D);
            q0 q0Var2 = this.E;
            if (q0Var2 != null) {
                iE4 += gl5.a.i(32, q0Var2.computeSize());
            }
            String str20 = this.F;
            if (str20 != null) {
                iE4 += gl5.a.j(33, str20);
            }
            String str21 = this.G;
            if (str21 != null) {
                iE4 += gl5.a.j(34, str21);
            }
            int iE5 = iE4 + gl5.a.e(35, this.H) + gl5.a.e(36, this.I);
            com.tencent.mm.protobuf.g gVar5 = this.f203942J;
            if (gVar5 != null) {
                iE5 += gl5.a.b(37, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.K;
            if (gVar6 != null) {
                iE5 += gl5.a.b(38, gVar6);
            }
            int iG = iE5 + gl5.a.g(39, 1, linkedList2);
            String str22 = this.M;
            if (str22 != null) {
                iG += gl5.a.j(40, str22);
            }
            return iG + gl5.a.e(41, this.N) + gl5.a.g(43, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList3.clear();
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
        if (iIntValue == 1) {
            this.f203943d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203944e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 6) {
            this.f203945f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 43) {
            linkedList.add(aVar3.k(iIntValue));
            return 0;
        }
        switch (iIntValue) {
            case 8:
                this.f203946g = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f203947h = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203948i = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203949m = aVar3.g(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 15:
                        this.f203950n = aVar3.k(iIntValue);
                        return 0;
                    case 16:
                        this.f203951o = aVar3.g(iIntValue);
                        return 0;
                    case 17:
                        this.f203952p = aVar3.g(iIntValue);
                        return 0;
                    case 18:
                        this.f203953q = aVar3.g(iIntValue);
                        return 0;
                    case 19:
                        this.f203954r = aVar3.g(iIntValue);
                        return 0;
                    case 20:
                        linkedList3.add(aVar3.k(iIntValue));
                        return 0;
                    case 21:
                        this.f203956t = aVar3.g(iIntValue);
                        return 0;
                    case 22:
                        this.f203957u = aVar3.g(iIntValue);
                        return 0;
                    case 23:
                        this.f203958v = aVar3.g(iIntValue);
                        return 0;
                    case 24:
                        this.f203959w = aVar3.g(iIntValue);
                        return 0;
                    case 25:
                        this.f203960x = aVar3.g(iIntValue);
                        return 0;
                    case 26:
                        this.f203961y = aVar3.g(iIntValue);
                        return 0;
                    case 27:
                        this.f203962z = aVar3.k(iIntValue);
                        return 0;
                    case 28:
                        this.A = aVar3.g(iIntValue);
                        return 0;
                    case 29:
                        this.B = aVar3.g(iIntValue);
                        return 0;
                    case 30:
                        this.C = aVar3.k(iIntValue);
                        return 0;
                    case 31:
                        this.D = aVar3.g(iIntValue);
                        return 0;
                    case 32:
                        LinkedList linkedListJ = aVar3.j(iIntValue);
                        int size = linkedListJ.size();
                        for (int i17 = 0; i17 < size; i17++) {
                            byte[] bArr = (byte[]) linkedListJ.get(i17);
                            q0 q0Var3 = new q0();
                            if (bArr != null && bArr.length > 0) {
                                q0Var3.parseFrom(bArr);
                            }
                            this.E = q0Var3;
                        }
                        return 0;
                    case 33:
                        this.F = aVar3.k(iIntValue);
                        return 0;
                    case 34:
                        this.G = aVar3.k(iIntValue);
                        return 0;
                    case 35:
                        this.H = aVar3.g(iIntValue);
                        return 0;
                    case 36:
                        this.I = aVar3.g(iIntValue);
                        return 0;
                    case 37:
                        this.f203942J = aVar3.d(iIntValue);
                        return 0;
                    case 38:
                        this.K = aVar3.d(iIntValue);
                        return 0;
                    case 39:
                        linkedList2.add(aVar3.k(iIntValue));
                        return 0;
                    case 40:
                        this.M = aVar3.k(iIntValue);
                        return 0;
                    case 41:
                        this.N = aVar3.g(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
