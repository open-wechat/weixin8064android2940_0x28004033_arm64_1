package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class tl0 extends com.tencent.mm.protobuf.f {
    public long A;
    public em0 C;
    public int E;
    public ll0 G;
    public wk0 I;
    public jl0 K;
    public um2 M;
    public hl0 P;
    public om2 Q;

    /* renamed from: d */
    public bm0 f410836d;

    /* renamed from: h */
    public il0 f410840h;

    /* renamed from: m */
    public lm0 f410842m;

    /* renamed from: o */
    public String f410844o;

    /* renamed from: q */
    public String f410846q;

    /* renamed from: s */
    public String f410848s;

    /* renamed from: u */
    public long f410850u;

    /* renamed from: y */
    public sl0 f410854y;

    /* renamed from: e */
    public boolean f410837e = false;

    /* renamed from: f */
    public LinkedList f410838f = new LinkedList();

    /* renamed from: g */
    public boolean f410839g = false;

    /* renamed from: i */
    public boolean f410841i = false;

    /* renamed from: n */
    public boolean f410843n = false;

    /* renamed from: p */
    public boolean f410845p = false;

    /* renamed from: r */
    public boolean f410847r = false;

    /* renamed from: t */
    public boolean f410849t = false;

    /* renamed from: v */
    public boolean f410851v = false;

    /* renamed from: w */
    public int f410852w = -1;

    /* renamed from: x */
    public boolean f410853x = false;

    /* renamed from: z */
    public boolean f410855z = false;
    public boolean B = false;
    public boolean D = false;
    public boolean F = false;
    public boolean H = false;

    /* renamed from: J */
    public boolean f410835J = false;
    public boolean L = false;
    public boolean N = false;

    public final tl0 b(wk0 wk0Var) {
        this.I = wk0Var;
        this.f410835J = true;
        return this;
    }

    public final tl0 c(int i16) {
        this.f410852w = i16;
        this.f410853x = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tl0)) {
            return false;
        }
        tl0 tl0Var = (tl0) fVar;
        return oy0.f.a(this.f410836d, tl0Var.f410836d) && oy0.f.a(this.f410838f, tl0Var.f410838f) && oy0.f.a(this.f410840h, tl0Var.f410840h) && oy0.f.a(this.f410842m, tl0Var.f410842m) && oy0.f.a(this.f410844o, tl0Var.f410844o) && oy0.f.a(this.f410846q, tl0Var.f410846q) && oy0.f.a(this.f410848s, tl0Var.f410848s) && oy0.f.a(Long.valueOf(this.f410850u), Long.valueOf(tl0Var.f410850u)) && oy0.f.a(Integer.valueOf(this.f410852w), Integer.valueOf(tl0Var.f410852w)) && oy0.f.a(this.f410854y, tl0Var.f410854y) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(tl0Var.A)) && oy0.f.a(this.C, tl0Var.C) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(tl0Var.E)) && oy0.f.a(this.G, tl0Var.G) && oy0.f.a(this.I, tl0Var.I) && oy0.f.a(this.K, tl0Var.K) && oy0.f.a(this.M, tl0Var.M) && oy0.f.a(this.P, tl0Var.P) && oy0.f.a(this.Q, tl0Var.Q);
    }

    public final tl0 d(LinkedList linkedList) {
        this.f410838f = linkedList;
        this.f410839g = true;
        return this;
    }

    public final tl0 e(String str) {
        this.f410848s = str;
        this.f410849t = true;
        return this;
    }

    public final tl0 f(long j16) {
        this.A = j16;
        this.B = true;
        return this;
    }

    public final tl0 g(um2 um2Var) {
        this.M = um2Var;
        this.N = true;
        return this;
    }

    public final tl0 i(il0 il0Var) {
        this.f410840h = il0Var;
        this.f410841i = true;
        return this;
    }

    public final tl0 j(jl0 jl0Var) {
        this.K = jl0Var;
        this.L = true;
        return this;
    }

    public final tl0 k(ll0 ll0Var) {
        this.G = ll0Var;
        this.H = true;
        return this;
    }

    public final tl0 m(sl0 sl0Var) {
        this.f410854y = sl0Var;
        this.f410855z = true;
        return this;
    }

    public final tl0 o(bm0 bm0Var) {
        this.f410836d = bm0Var;
        this.f410837e = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bm0 bm0Var = this.f410836d;
            if (bm0Var != null) {
                aVar.i(1, bm0Var.computeSize());
                this.f410836d.writeFields(aVar);
            }
            aVar.g(2, 8, this.f410838f);
            il0 il0Var = this.f410840h;
            if (il0Var != null) {
                aVar.i(3, il0Var.computeSize());
                this.f410840h.writeFields(aVar);
            }
            lm0 lm0Var = this.f410842m;
            if (lm0Var != null) {
                aVar.i(4, lm0Var.computeSize());
                this.f410842m.writeFields(aVar);
            }
            String str = this.f410844o;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f410846q;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f410848s;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            if (this.f410851v) {
                aVar.h(8, this.f410850u);
            }
            if (this.f410853x) {
                aVar.e(91, this.f410852w);
            }
            sl0 sl0Var = this.f410854y;
            if (sl0Var != null) {
                aVar.i(10, sl0Var.computeSize());
                this.f410854y.writeFields(aVar);
            }
            if (this.B) {
                aVar.h(11, this.A);
            }
            em0 em0Var = this.C;
            if (em0Var != null) {
                aVar.i(12, em0Var.computeSize());
                this.C.writeFields(aVar);
            }
            if (this.F) {
                aVar.e(13, this.E);
            }
            ll0 ll0Var = this.G;
            if (ll0Var != null) {
                aVar.i(14, ll0Var.computeSize());
                this.G.writeFields(aVar);
            }
            wk0 wk0Var = this.I;
            if (wk0Var != null) {
                aVar.i(15, wk0Var.computeSize());
                this.I.writeFields(aVar);
            }
            jl0 jl0Var = this.K;
            if (jl0Var != null) {
                aVar.i(16, jl0Var.computeSize());
                this.K.writeFields(aVar);
            }
            um2 um2Var = this.M;
            if (um2Var != null) {
                aVar.i(17, um2Var.computeSize());
                this.M.writeFields(aVar);
            }
            hl0 hl0Var = this.P;
            if (hl0Var != null) {
                aVar.i(18, hl0Var.computeSize());
                this.P.writeFields(aVar);
            }
            om2 om2Var = this.Q;
            if (om2Var != null) {
                aVar.i(19, om2Var.computeSize());
                this.Q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bm0 bm0Var2 = this.f410836d;
            int i17 = (bm0Var2 != null ? gl5.a.i(1, bm0Var2.computeSize()) + 0 : 0) + gl5.a.g(2, 8, this.f410838f);
            il0 il0Var2 = this.f410840h;
            if (il0Var2 != null) {
                i17 += gl5.a.i(3, il0Var2.computeSize());
            }
            lm0 lm0Var2 = this.f410842m;
            if (lm0Var2 != null) {
                i17 += gl5.a.i(4, lm0Var2.computeSize());
            }
            String str4 = this.f410844o;
            if (str4 != null) {
                i17 += gl5.a.j(5, str4);
            }
            String str5 = this.f410846q;
            if (str5 != null) {
                i17 += gl5.a.j(6, str5);
            }
            String str6 = this.f410848s;
            if (str6 != null) {
                i17 += gl5.a.j(7, str6);
            }
            if (this.f410851v) {
                i17 += gl5.a.h(8, this.f410850u);
            }
            if (this.f410853x) {
                i17 += gl5.a.e(91, this.f410852w);
            }
            sl0 sl0Var2 = this.f410854y;
            if (sl0Var2 != null) {
                i17 += gl5.a.i(10, sl0Var2.computeSize());
            }
            if (this.B) {
                i17 += gl5.a.h(11, this.A);
            }
            em0 em0Var2 = this.C;
            if (em0Var2 != null) {
                i17 += gl5.a.i(12, em0Var2.computeSize());
            }
            if (this.F) {
                i17 += gl5.a.e(13, this.E);
            }
            ll0 ll0Var2 = this.G;
            if (ll0Var2 != null) {
                i17 += gl5.a.i(14, ll0Var2.computeSize());
            }
            wk0 wk0Var2 = this.I;
            if (wk0Var2 != null) {
                i17 += gl5.a.i(15, wk0Var2.computeSize());
            }
            jl0 jl0Var2 = this.K;
            if (jl0Var2 != null) {
                i17 += gl5.a.i(16, jl0Var2.computeSize());
            }
            um2 um2Var2 = this.M;
            if (um2Var2 != null) {
                i17 += gl5.a.i(17, um2Var2.computeSize());
            }
            hl0 hl0Var2 = this.P;
            if (hl0Var2 != null) {
                i17 += gl5.a.i(18, hl0Var2.computeSize());
            }
            om2 om2Var2 = this.Q;
            return om2Var2 != null ? i17 + gl5.a.i(19, om2Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410838f.clear();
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
        tl0 tl0Var = (tl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 91) {
            tl0Var.f410852w = aVar3.g(iIntValue);
            tl0Var.f410853x = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    bm0 bm0Var3 = new bm0();
                    if (bArr2 != null && bArr2.length > 0) {
                        bm0Var3.parseFrom(bArr2);
                    }
                    tl0Var.f410836d = bm0Var3;
                }
                tl0Var.f410837e = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    zk0 zk0Var = new zk0();
                    if (bArr3 != null && bArr3.length > 0) {
                        zk0Var.parseFrom(bArr3);
                    }
                    tl0Var.f410838f.add(zk0Var);
                }
                tl0Var.f410839g = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    il0 il0Var3 = new il0();
                    if (bArr4 != null && bArr4.length > 0) {
                        il0Var3.parseFrom(bArr4);
                    }
                    tl0Var.f410840h = il0Var3;
                }
                tl0Var.f410841i = true;
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    lm0 lm0Var3 = new lm0();
                    if (bArr5 != null && bArr5.length > 0) {
                        lm0Var3.parseFrom(bArr5);
                    }
                    tl0Var.f410842m = lm0Var3;
                }
                tl0Var.f410843n = true;
                return 0;
            case 5:
                tl0Var.f410844o = aVar3.k(iIntValue);
                tl0Var.f410845p = true;
                return 0;
            case 6:
                tl0Var.f410846q = aVar3.k(iIntValue);
                tl0Var.f410847r = true;
                return 0;
            case 7:
                tl0Var.f410848s = aVar3.k(iIntValue);
                tl0Var.f410849t = true;
                return 0;
            case 8:
                tl0Var.f410850u = aVar3.i(iIntValue);
                tl0Var.f410851v = true;
                return 0;
            default:
                switch (iIntValue) {
                    case 10:
                        LinkedList linkedListJ5 = aVar3.j(iIntValue);
                        int size5 = linkedListJ5.size();
                        for (int i28 = 0; i28 < size5; i28++) {
                            byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                            sl0 sl0Var3 = new sl0();
                            if (bArr6 != null && bArr6.length > 0) {
                                sl0Var3.parseFrom(bArr6);
                            }
                            tl0Var.f410854y = sl0Var3;
                        }
                        tl0Var.f410855z = true;
                        return 0;
                    case 11:
                        tl0Var.A = aVar3.i(iIntValue);
                        tl0Var.B = true;
                        return 0;
                    case 12:
                        LinkedList linkedListJ6 = aVar3.j(iIntValue);
                        int size6 = linkedListJ6.size();
                        for (int i29 = 0; i29 < size6; i29++) {
                            byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                            em0 em0Var3 = new em0();
                            if (bArr7 != null && bArr7.length > 0) {
                                em0Var3.parseFrom(bArr7);
                            }
                            tl0Var.C = em0Var3;
                        }
                        tl0Var.D = true;
                        return 0;
                    case 13:
                        tl0Var.E = aVar3.g(iIntValue);
                        tl0Var.F = true;
                        return 0;
                    case 14:
                        LinkedList linkedListJ7 = aVar3.j(iIntValue);
                        int size7 = linkedListJ7.size();
                        for (int i36 = 0; i36 < size7; i36++) {
                            byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                            ll0 ll0Var3 = new ll0();
                            if (bArr8 != null && bArr8.length > 0) {
                                ll0Var3.parseFrom(bArr8);
                            }
                            tl0Var.G = ll0Var3;
                        }
                        tl0Var.H = true;
                        return 0;
                    case 15:
                        LinkedList linkedListJ8 = aVar3.j(iIntValue);
                        int size8 = linkedListJ8.size();
                        for (int i37 = 0; i37 < size8; i37++) {
                            byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                            wk0 wk0Var3 = new wk0();
                            if (bArr9 != null && bArr9.length > 0) {
                                wk0Var3.parseFrom(bArr9);
                            }
                            tl0Var.I = wk0Var3;
                        }
                        tl0Var.f410835J = true;
                        return 0;
                    case 16:
                        LinkedList linkedListJ9 = aVar3.j(iIntValue);
                        int size9 = linkedListJ9.size();
                        for (int i38 = 0; i38 < size9; i38++) {
                            byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                            jl0 jl0Var3 = new jl0();
                            if (bArr10 != null && bArr10.length > 0) {
                                jl0Var3.parseFrom(bArr10);
                            }
                            tl0Var.K = jl0Var3;
                        }
                        tl0Var.L = true;
                        return 0;
                    case 17:
                        LinkedList linkedListJ10 = aVar3.j(iIntValue);
                        int size10 = linkedListJ10.size();
                        for (int i39 = 0; i39 < size10; i39++) {
                            byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                            um2 um2Var3 = new um2();
                            if (bArr11 != null && bArr11.length > 0) {
                                um2Var3.parseFrom(bArr11);
                            }
                            tl0Var.M = um2Var3;
                        }
                        tl0Var.N = true;
                        return 0;
                    case 18:
                        LinkedList linkedListJ11 = aVar3.j(iIntValue);
                        int size11 = linkedListJ11.size();
                        for (int i46 = 0; i46 < size11; i46++) {
                            byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                            hl0 hl0Var3 = new hl0();
                            if (bArr12 != null && bArr12.length > 0) {
                                hl0Var3.parseFrom(bArr12);
                            }
                            tl0Var.P = hl0Var3;
                        }
                        tl0Var.getClass();
                        return 0;
                    case 19:
                        LinkedList linkedListJ12 = aVar3.j(iIntValue);
                        int size12 = linkedListJ12.size();
                        for (int i47 = 0; i47 < size12; i47++) {
                            byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                            om2 om2Var3 = new om2();
                            if (bArr13 != null && bArr13.length > 0) {
                                om2Var3.parseFrom(bArr13);
                            }
                            tl0Var.Q = om2Var3;
                        }
                        tl0Var.getClass();
                        return 0;
                    default:
                        return -1;
                }
        }
    }

    public final tl0 p(String str) {
        this.f410846q = str;
        this.f410847r = true;
        return this;
    }

    public final tl0 r(em0 em0Var) {
        this.C = em0Var;
        this.D = true;
        return this;
    }

    public final tl0 s(lm0 lm0Var) {
        this.f410842m = lm0Var;
        this.f410843n = true;
        return this;
    }

    public final tl0 t(int i16) {
        this.E = i16;
        this.F = true;
        return this;
    }
}
