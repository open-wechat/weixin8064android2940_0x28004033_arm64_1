package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class bq6 extends com.tencent.mm.protobuf.f {
    public nh5 A;
    public int B;
    public nh5 C;
    public int D;
    public int E;
    public int F;
    public ns3 G;
    public nh5 H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f395830J;
    public int K;
    public LinkedList L = new LinkedList();
    public bc5 M;
    public cb0 N;
    public x93 P;

    /* renamed from: d, reason: collision with root package name */
    public hq6 f395831d;

    /* renamed from: e, reason: collision with root package name */
    public hq6 f395832e;

    /* renamed from: f, reason: collision with root package name */
    public int f395833f;

    /* renamed from: g, reason: collision with root package name */
    public lo6 f395834g;

    /* renamed from: h, reason: collision with root package name */
    public lo6 f395835h;

    /* renamed from: i, reason: collision with root package name */
    public int f395836i;

    /* renamed from: m, reason: collision with root package name */
    public int f395837m;

    /* renamed from: n, reason: collision with root package name */
    public int f395838n;

    /* renamed from: o, reason: collision with root package name */
    public int f395839o;

    /* renamed from: p, reason: collision with root package name */
    public nh5 f395840p;

    /* renamed from: q, reason: collision with root package name */
    public int f395841q;

    /* renamed from: r, reason: collision with root package name */
    public lo6 f395842r;

    /* renamed from: s, reason: collision with root package name */
    public int f395843s;

    /* renamed from: t, reason: collision with root package name */
    public int f395844t;

    /* renamed from: u, reason: collision with root package name */
    public int f395845u;

    /* renamed from: v, reason: collision with root package name */
    public int f395846v;

    /* renamed from: w, reason: collision with root package name */
    public int f395847w;

    /* renamed from: x, reason: collision with root package name */
    public int f395848x;

    /* renamed from: y, reason: collision with root package name */
    public int f395849y;

    /* renamed from: z, reason: collision with root package name */
    public nh5 f395850z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bq6)) {
            return false;
        }
        bq6 bq6Var = (bq6) fVar;
        return oy0.f.a(this.f395831d, bq6Var.f395831d) && oy0.f.a(this.f395832e, bq6Var.f395832e) && oy0.f.a(Integer.valueOf(this.f395833f), Integer.valueOf(bq6Var.f395833f)) && oy0.f.a(this.f395834g, bq6Var.f395834g) && oy0.f.a(this.f395835h, bq6Var.f395835h) && oy0.f.a(Integer.valueOf(this.f395836i), Integer.valueOf(bq6Var.f395836i)) && oy0.f.a(Integer.valueOf(this.f395837m), Integer.valueOf(bq6Var.f395837m)) && oy0.f.a(Integer.valueOf(this.f395838n), Integer.valueOf(bq6Var.f395838n)) && oy0.f.a(Integer.valueOf(this.f395839o), Integer.valueOf(bq6Var.f395839o)) && oy0.f.a(this.f395840p, bq6Var.f395840p) && oy0.f.a(Integer.valueOf(this.f395841q), Integer.valueOf(bq6Var.f395841q)) && oy0.f.a(this.f395842r, bq6Var.f395842r) && oy0.f.a(Integer.valueOf(this.f395843s), Integer.valueOf(bq6Var.f395843s)) && oy0.f.a(Integer.valueOf(this.f395844t), Integer.valueOf(bq6Var.f395844t)) && oy0.f.a(Integer.valueOf(this.f395845u), Integer.valueOf(bq6Var.f395845u)) && oy0.f.a(Integer.valueOf(this.f395846v), Integer.valueOf(bq6Var.f395846v)) && oy0.f.a(Integer.valueOf(this.f395847w), Integer.valueOf(bq6Var.f395847w)) && oy0.f.a(Integer.valueOf(this.f395848x), Integer.valueOf(bq6Var.f395848x)) && oy0.f.a(Integer.valueOf(this.f395849y), Integer.valueOf(bq6Var.f395849y)) && oy0.f.a(this.f395850z, bq6Var.f395850z) && oy0.f.a(this.A, bq6Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(bq6Var.B)) && oy0.f.a(this.C, bq6Var.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(bq6Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(bq6Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(bq6Var.F)) && oy0.f.a(this.G, bq6Var.G) && oy0.f.a(this.H, bq6Var.H) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(bq6Var.I)) && oy0.f.a(this.f395830J, bq6Var.f395830J) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(bq6Var.K)) && oy0.f.a(this.L, bq6Var.L) && oy0.f.a(this.M, bq6Var.M) && oy0.f.a(this.N, bq6Var.N) && oy0.f.a(this.P, bq6Var.P);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            hq6 hq6Var = this.f395831d;
            if (hq6Var != null) {
                aVar.i(1, hq6Var.computeSize());
                this.f395831d.writeFields(aVar);
            }
            hq6 hq6Var2 = this.f395832e;
            if (hq6Var2 != null) {
                aVar.i(2, hq6Var2.computeSize());
                this.f395832e.writeFields(aVar);
            }
            aVar.e(3, this.f395833f);
            lo6 lo6Var = this.f395834g;
            if (lo6Var != null) {
                aVar.i(4, lo6Var.computeSize());
                this.f395834g.writeFields(aVar);
            }
            lo6 lo6Var2 = this.f395835h;
            if (lo6Var2 != null) {
                aVar.i(5, lo6Var2.computeSize());
                this.f395835h.writeFields(aVar);
            }
            aVar.e(6, this.f395836i);
            aVar.e(7, this.f395837m);
            aVar.e(8, this.f395838n);
            aVar.e(9, this.f395839o);
            nh5 nh5Var = this.f395840p;
            if (nh5Var != null) {
                aVar.i(10, nh5Var.computeSize());
                this.f395840p.writeFields(aVar);
            }
            aVar.e(11, this.f395841q);
            lo6 lo6Var3 = this.f395842r;
            if (lo6Var3 != null) {
                aVar.i(12, lo6Var3.computeSize());
                this.f395842r.writeFields(aVar);
            }
            aVar.e(13, this.f395843s);
            aVar.e(14, this.f395844t);
            aVar.e(15, this.f395845u);
            aVar.e(16, this.f395846v);
            aVar.e(17, this.f395847w);
            aVar.e(18, this.f395848x);
            aVar.e(19, this.f395849y);
            nh5 nh5Var2 = this.f395850z;
            if (nh5Var2 != null) {
                aVar.i(20, nh5Var2.computeSize());
                this.f395850z.writeFields(aVar);
            }
            nh5 nh5Var3 = this.A;
            if (nh5Var3 != null) {
                aVar.i(21, nh5Var3.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.e(22, this.B);
            nh5 nh5Var4 = this.C;
            if (nh5Var4 != null) {
                aVar.i(23, nh5Var4.computeSize());
                this.C.writeFields(aVar);
            }
            aVar.e(24, this.D);
            aVar.e(25, this.E);
            aVar.e(26, this.F);
            ns3 ns3Var = this.G;
            if (ns3Var != null) {
                aVar.i(27, ns3Var.computeSize());
                this.G.writeFields(aVar);
            }
            nh5 nh5Var5 = this.H;
            if (nh5Var5 != null) {
                aVar.i(28, nh5Var5.computeSize());
                this.H.writeFields(aVar);
            }
            aVar.e(29, this.I);
            String str = this.f395830J;
            if (str != null) {
                aVar.j(30, str);
            }
            aVar.e(31, this.K);
            aVar.g(32, 8, this.L);
            bc5 bc5Var = this.M;
            if (bc5Var != null) {
                aVar.i(33, bc5Var.computeSize());
                this.M.writeFields(aVar);
            }
            cb0 cb0Var = this.N;
            if (cb0Var != null) {
                aVar.i(34, cb0Var.computeSize());
                this.N.writeFields(aVar);
            }
            x93 x93Var = this.P;
            if (x93Var != null) {
                aVar.i(35, x93Var.computeSize());
                this.P.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            hq6 hq6Var3 = this.f395831d;
            int i17 = hq6Var3 != null ? gl5.a.i(1, hq6Var3.computeSize()) + 0 : 0;
            hq6 hq6Var4 = this.f395832e;
            if (hq6Var4 != null) {
                i17 += gl5.a.i(2, hq6Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f395833f);
            lo6 lo6Var4 = this.f395834g;
            if (lo6Var4 != null) {
                iE += gl5.a.i(4, lo6Var4.computeSize());
            }
            lo6 lo6Var5 = this.f395835h;
            if (lo6Var5 != null) {
                iE += gl5.a.i(5, lo6Var5.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.f395836i) + gl5.a.e(7, this.f395837m) + gl5.a.e(8, this.f395838n) + gl5.a.e(9, this.f395839o);
            nh5 nh5Var6 = this.f395840p;
            if (nh5Var6 != null) {
                iE2 += gl5.a.i(10, nh5Var6.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(11, this.f395841q);
            lo6 lo6Var6 = this.f395842r;
            if (lo6Var6 != null) {
                iE3 += gl5.a.i(12, lo6Var6.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(13, this.f395843s) + gl5.a.e(14, this.f395844t) + gl5.a.e(15, this.f395845u) + gl5.a.e(16, this.f395846v) + gl5.a.e(17, this.f395847w) + gl5.a.e(18, this.f395848x) + gl5.a.e(19, this.f395849y);
            nh5 nh5Var7 = this.f395850z;
            if (nh5Var7 != null) {
                iE4 += gl5.a.i(20, nh5Var7.computeSize());
            }
            nh5 nh5Var8 = this.A;
            if (nh5Var8 != null) {
                iE4 += gl5.a.i(21, nh5Var8.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(22, this.B);
            nh5 nh5Var9 = this.C;
            if (nh5Var9 != null) {
                iE5 += gl5.a.i(23, nh5Var9.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(24, this.D) + gl5.a.e(25, this.E) + gl5.a.e(26, this.F);
            ns3 ns3Var2 = this.G;
            if (ns3Var2 != null) {
                iE6 += gl5.a.i(27, ns3Var2.computeSize());
            }
            nh5 nh5Var10 = this.H;
            if (nh5Var10 != null) {
                iE6 += gl5.a.i(28, nh5Var10.computeSize());
            }
            int iE7 = iE6 + gl5.a.e(29, this.I);
            String str2 = this.f395830J;
            if (str2 != null) {
                iE7 += gl5.a.j(30, str2);
            }
            int iE8 = iE7 + gl5.a.e(31, this.K) + gl5.a.g(32, 8, this.L);
            bc5 bc5Var2 = this.M;
            if (bc5Var2 != null) {
                iE8 += gl5.a.i(33, bc5Var2.computeSize());
            }
            cb0 cb0Var2 = this.N;
            if (cb0Var2 != null) {
                iE8 += gl5.a.i(34, cb0Var2.computeSize());
            }
            x93 x93Var2 = this.P;
            return x93Var2 != null ? iE8 + gl5.a.i(35, x93Var2.computeSize()) : iE8;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.L.clear();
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
        bq6 bq6Var = (bq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    hq6 hq6Var5 = new hq6();
                    if (bArr2 != null && bArr2.length > 0) {
                        hq6Var5.parseFrom(bArr2);
                    }
                    bq6Var.f395831d = hq6Var5;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    hq6 hq6Var6 = new hq6();
                    if (bArr3 != null && bArr3.length > 0) {
                        hq6Var6.parseFrom(bArr3);
                    }
                    bq6Var.f395832e = hq6Var6;
                }
                return 0;
            case 3:
                bq6Var.f395833f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    lo6 lo6Var7 = new lo6();
                    if (bArr4 != null && bArr4.length > 0) {
                        lo6Var7.parseFrom(bArr4);
                    }
                    bq6Var.f395834g = lo6Var7;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    lo6 lo6Var8 = new lo6();
                    if (bArr5 != null && bArr5.length > 0) {
                        lo6Var8.parseFrom(bArr5);
                    }
                    bq6Var.f395835h = lo6Var8;
                }
                return 0;
            case 6:
                bq6Var.f395836i = aVar3.g(iIntValue);
                return 0;
            case 7:
                bq6Var.f395837m = aVar3.g(iIntValue);
                return 0;
            case 8:
                bq6Var.f395838n = aVar3.g(iIntValue);
                return 0;
            case 9:
                bq6Var.f395839o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var11 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var11.b(bArr6);
                    }
                    bq6Var.f395840p = nh5Var11;
                }
                return 0;
            case 11:
                bq6Var.f395841q = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    lo6 lo6Var9 = new lo6();
                    if (bArr7 != null && bArr7.length > 0) {
                        lo6Var9.parseFrom(bArr7);
                    }
                    bq6Var.f395842r = lo6Var9;
                }
                return 0;
            case 13:
                bq6Var.f395843s = aVar3.g(iIntValue);
                return 0;
            case 14:
                bq6Var.f395844t = aVar3.g(iIntValue);
                return 0;
            case 15:
                bq6Var.f395845u = aVar3.g(iIntValue);
                return 0;
            case 16:
                bq6Var.f395846v = aVar3.g(iIntValue);
                return 0;
            case 17:
                bq6Var.f395847w = aVar3.g(iIntValue);
                return 0;
            case 18:
                bq6Var.f395848x = aVar3.g(iIntValue);
                return 0;
            case 19:
                bq6Var.f395849y = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    nh5 nh5Var12 = new nh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        nh5Var12.b(bArr8);
                    }
                    bq6Var.f395850z = nh5Var12;
                }
                return 0;
            case 21:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    nh5 nh5Var13 = new nh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        nh5Var13.b(bArr9);
                    }
                    bq6Var.A = nh5Var13;
                }
                return 0;
            case 22:
                bq6Var.B = aVar3.g(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    nh5 nh5Var14 = new nh5();
                    if (bArr10 != null && bArr10.length > 0) {
                        nh5Var14.b(bArr10);
                    }
                    bq6Var.C = nh5Var14;
                }
                return 0;
            case 24:
                bq6Var.D = aVar3.g(iIntValue);
                return 0;
            case 25:
                bq6Var.E = aVar3.g(iIntValue);
                return 0;
            case 26:
                bq6Var.F = aVar3.g(iIntValue);
                return 0;
            case 27:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    ns3 ns3Var3 = new ns3();
                    if (bArr11 != null && bArr11.length > 0) {
                        ns3Var3.parseFrom(bArr11);
                    }
                    bq6Var.G = ns3Var3;
                }
                return 0;
            case 28:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    nh5 nh5Var15 = new nh5();
                    if (bArr12 != null && bArr12.length > 0) {
                        nh5Var15.b(bArr12);
                    }
                    bq6Var.H = nh5Var15;
                }
                return 0;
            case 29:
                bq6Var.I = aVar3.g(iIntValue);
                return 0;
            case 30:
                bq6Var.f395830J = aVar3.k(iIntValue);
                return 0;
            case 31:
                bq6Var.K = aVar3.g(iIntValue);
                return 0;
            case 32:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    cq6 cq6Var = new cq6();
                    if (bArr13 != null && bArr13.length > 0) {
                        cq6Var.parseFrom(bArr13);
                    }
                    bq6Var.L.add(cq6Var);
                }
                return 0;
            case 33:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    bc5 bc5Var3 = new bc5();
                    if (bArr14 != null && bArr14.length > 0) {
                        bc5Var3.parseFrom(bArr14);
                    }
                    bq6Var.M = bc5Var3;
                }
                return 0;
            case 34:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    cb0 cb0Var3 = new cb0();
                    if (bArr15 != null && bArr15.length > 0) {
                        cb0Var3.parseFrom(bArr15);
                    }
                    bq6Var.N = cb0Var3;
                }
                return 0;
            case 35:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    x93 x93Var3 = new x93();
                    if (bArr16 != null && bArr16.length > 0) {
                        x93Var3.parseFrom(bArr16);
                    }
                    bq6Var.P = x93Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
