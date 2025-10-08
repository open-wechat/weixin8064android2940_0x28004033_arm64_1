package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class dx5 extends df5 {
    public String A;
    public uq B;
    public int C;
    public yu5 E;
    public nh5 F;
    public nh5 G;
    public xp4 H;
    public int I;
    public String K;
    public wv5 L;
    public int M;
    public int P;
    public nh5 R;
    public String S;

    /* renamed from: d, reason: collision with root package name */
    public nh5 f397730d;

    /* renamed from: e, reason: collision with root package name */
    public int f397731e;

    /* renamed from: g, reason: collision with root package name */
    public int f397733g;

    /* renamed from: h, reason: collision with root package name */
    public int f397734h;

    /* renamed from: i, reason: collision with root package name */
    public String f397735i;

    /* renamed from: m, reason: collision with root package name */
    public int f397736m;

    /* renamed from: n, reason: collision with root package name */
    public int f397737n;

    /* renamed from: p, reason: collision with root package name */
    public int f397739p;

    /* renamed from: q, reason: collision with root package name */
    public long f397740q;

    /* renamed from: r, reason: collision with root package name */
    public int f397741r;

    /* renamed from: t, reason: collision with root package name */
    public wc6 f397743t;

    /* renamed from: u, reason: collision with root package name */
    public int f397744u;

    /* renamed from: w, reason: collision with root package name */
    public ax5 f397746w;

    /* renamed from: x, reason: collision with root package name */
    public cx5 f397747x;

    /* renamed from: y, reason: collision with root package name */
    public hx5 f397748y;

    /* renamed from: z, reason: collision with root package name */
    public nh5 f397749z;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f397732f = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f397738o = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public LinkedList f397742s = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public LinkedList f397745v = new LinkedList();
    public final LinkedList D = new LinkedList();

    /* renamed from: J, reason: collision with root package name */
    public LinkedList f397729J = new LinkedList();
    public LinkedList N = new LinkedList();
    public LinkedList Q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dx5)) {
            return false;
        }
        dx5 dx5Var = (dx5) fVar;
        return oy0.f.a(this.BaseRequest, dx5Var.BaseRequest) && oy0.f.a(this.f397730d, dx5Var.f397730d) && oy0.f.a(Integer.valueOf(this.f397731e), Integer.valueOf(dx5Var.f397731e)) && oy0.f.a(this.f397732f, dx5Var.f397732f) && oy0.f.a(Integer.valueOf(this.f397733g), Integer.valueOf(dx5Var.f397733g)) && oy0.f.a(Integer.valueOf(this.f397734h), Integer.valueOf(dx5Var.f397734h)) && oy0.f.a(this.f397735i, dx5Var.f397735i) && oy0.f.a(Integer.valueOf(this.f397736m), Integer.valueOf(dx5Var.f397736m)) && oy0.f.a(Integer.valueOf(this.f397737n), Integer.valueOf(dx5Var.f397737n)) && oy0.f.a(this.f397738o, dx5Var.f397738o) && oy0.f.a(Integer.valueOf(this.f397739p), Integer.valueOf(dx5Var.f397739p)) && oy0.f.a(Long.valueOf(this.f397740q), Long.valueOf(dx5Var.f397740q)) && oy0.f.a(Integer.valueOf(this.f397741r), Integer.valueOf(dx5Var.f397741r)) && oy0.f.a(this.f397742s, dx5Var.f397742s) && oy0.f.a(this.f397743t, dx5Var.f397743t) && oy0.f.a(Integer.valueOf(this.f397744u), Integer.valueOf(dx5Var.f397744u)) && oy0.f.a(this.f397745v, dx5Var.f397745v) && oy0.f.a(this.f397746w, dx5Var.f397746w) && oy0.f.a(this.f397747x, dx5Var.f397747x) && oy0.f.a(this.f397748y, dx5Var.f397748y) && oy0.f.a(this.f397749z, dx5Var.f397749z) && oy0.f.a(this.A, dx5Var.A) && oy0.f.a(this.B, dx5Var.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(dx5Var.C)) && oy0.f.a(this.D, dx5Var.D) && oy0.f.a(this.E, dx5Var.E) && oy0.f.a(this.F, dx5Var.F) && oy0.f.a(this.G, dx5Var.G) && oy0.f.a(this.H, dx5Var.H) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(dx5Var.I)) && oy0.f.a(this.f397729J, dx5Var.f397729J) && oy0.f.a(this.K, dx5Var.K) && oy0.f.a(this.L, dx5Var.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(dx5Var.M)) && oy0.f.a(this.N, dx5Var.N) && oy0.f.a(Integer.valueOf(this.P), Integer.valueOf(dx5Var.P)) && oy0.f.a(this.Q, dx5Var.Q) && oy0.f.a(this.R, dx5Var.R) && oy0.f.a(this.S, dx5Var.S);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.D;
        LinkedList linkedList2 = this.f397738o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            nh5 nh5Var = this.f397730d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f397730d.writeFields(aVar);
            }
            aVar.e(3, this.f397731e);
            aVar.g(4, 8, this.f397732f);
            aVar.e(5, this.f397733g);
            aVar.e(6, this.f397734h);
            String str = this.f397735i;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.e(8, this.f397736m);
            aVar.e(9, this.f397737n);
            aVar.g(10, 8, linkedList2);
            aVar.e(11, this.f397739p);
            aVar.h(12, this.f397740q);
            aVar.e(13, this.f397741r);
            aVar.g(14, 8, this.f397742s);
            wc6 wc6Var = this.f397743t;
            if (wc6Var != null) {
                aVar.i(15, wc6Var.computeSize());
                this.f397743t.writeFields(aVar);
            }
            aVar.e(16, this.f397744u);
            aVar.g(17, 8, this.f397745v);
            ax5 ax5Var = this.f397746w;
            if (ax5Var != null) {
                aVar.i(18, ax5Var.computeSize());
                this.f397746w.writeFields(aVar);
            }
            cx5 cx5Var = this.f397747x;
            if (cx5Var != null) {
                aVar.i(19, cx5Var.computeSize());
                this.f397747x.writeFields(aVar);
            }
            hx5 hx5Var = this.f397748y;
            if (hx5Var != null) {
                aVar.i(20, hx5Var.computeSize());
                this.f397748y.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f397749z;
            if (nh5Var2 != null) {
                aVar.i(21, nh5Var2.computeSize());
                this.f397749z.writeFields(aVar);
            }
            String str2 = this.A;
            if (str2 != null) {
                aVar.j(22, str2);
            }
            uq uqVar = this.B;
            if (uqVar != null) {
                aVar.i(23, uqVar.computeSize());
                this.B.writeFields(aVar);
            }
            aVar.e(24, this.C);
            aVar.g(25, 8, linkedList);
            yu5 yu5Var = this.E;
            if (yu5Var != null) {
                aVar.i(26, yu5Var.computeSize());
                this.E.writeFields(aVar);
            }
            nh5 nh5Var3 = this.F;
            if (nh5Var3 != null) {
                aVar.i(27, nh5Var3.computeSize());
                this.F.writeFields(aVar);
            }
            nh5 nh5Var4 = this.G;
            if (nh5Var4 != null) {
                aVar.i(28, nh5Var4.computeSize());
                this.G.writeFields(aVar);
            }
            xp4 xp4Var = this.H;
            if (xp4Var != null) {
                aVar.i(29, xp4Var.computeSize());
                this.H.writeFields(aVar);
            }
            aVar.e(32, this.I);
            aVar.g(33, 8, this.f397729J);
            String str3 = this.K;
            if (str3 != null) {
                aVar.j(34, str3);
            }
            wv5 wv5Var = this.L;
            if (wv5Var != null) {
                aVar.i(35, wv5Var.computeSize());
                this.L.writeFields(aVar);
            }
            aVar.e(36, this.M);
            aVar.k(37, 2, this.N);
            aVar.e(38, this.P);
            aVar.k(39, 2, this.Q);
            nh5 nh5Var5 = this.R;
            if (nh5Var5 != null) {
                aVar.i(40, nh5Var5.computeSize());
                this.R.writeFields(aVar);
            }
            String str4 = this.S;
            if (str4 == null) {
                return 0;
            }
            aVar.j(41, str4);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var6 = this.f397730d;
            if (nh5Var6 != null) {
                i17 += gl5.a.i(2, nh5Var6.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f397731e) + gl5.a.g(4, 8, this.f397732f) + gl5.a.e(5, this.f397733g) + gl5.a.e(6, this.f397734h);
            String str5 = this.f397735i;
            if (str5 != null) {
                iE += gl5.a.j(7, str5);
            }
            int iE2 = iE + gl5.a.e(8, this.f397736m) + gl5.a.e(9, this.f397737n) + gl5.a.g(10, 8, linkedList2) + gl5.a.e(11, this.f397739p) + gl5.a.h(12, this.f397740q) + gl5.a.e(13, this.f397741r) + gl5.a.g(14, 8, this.f397742s);
            wc6 wc6Var2 = this.f397743t;
            if (wc6Var2 != null) {
                iE2 += gl5.a.i(15, wc6Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(16, this.f397744u) + gl5.a.g(17, 8, this.f397745v);
            ax5 ax5Var2 = this.f397746w;
            if (ax5Var2 != null) {
                iE3 += gl5.a.i(18, ax5Var2.computeSize());
            }
            cx5 cx5Var2 = this.f397747x;
            if (cx5Var2 != null) {
                iE3 += gl5.a.i(19, cx5Var2.computeSize());
            }
            hx5 hx5Var2 = this.f397748y;
            if (hx5Var2 != null) {
                iE3 += gl5.a.i(20, hx5Var2.computeSize());
            }
            nh5 nh5Var7 = this.f397749z;
            if (nh5Var7 != null) {
                iE3 += gl5.a.i(21, nh5Var7.computeSize());
            }
            String str6 = this.A;
            if (str6 != null) {
                iE3 += gl5.a.j(22, str6);
            }
            uq uqVar2 = this.B;
            if (uqVar2 != null) {
                iE3 += gl5.a.i(23, uqVar2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(24, this.C) + gl5.a.g(25, 8, linkedList);
            yu5 yu5Var2 = this.E;
            if (yu5Var2 != null) {
                iE4 += gl5.a.i(26, yu5Var2.computeSize());
            }
            nh5 nh5Var8 = this.F;
            if (nh5Var8 != null) {
                iE4 += gl5.a.i(27, nh5Var8.computeSize());
            }
            nh5 nh5Var9 = this.G;
            if (nh5Var9 != null) {
                iE4 += gl5.a.i(28, nh5Var9.computeSize());
            }
            xp4 xp4Var2 = this.H;
            if (xp4Var2 != null) {
                iE4 += gl5.a.i(29, xp4Var2.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(32, this.I) + gl5.a.g(33, 8, this.f397729J);
            String str7 = this.K;
            if (str7 != null) {
                iE5 += gl5.a.j(34, str7);
            }
            wv5 wv5Var2 = this.L;
            if (wv5Var2 != null) {
                iE5 += gl5.a.i(35, wv5Var2.computeSize());
            }
            int iE6 = iE5 + gl5.a.e(36, this.M) + gl5.a.k(37, 2, this.N) + gl5.a.e(38, this.P) + gl5.a.k(39, 2, this.Q);
            nh5 nh5Var10 = this.R;
            if (nh5Var10 != null) {
                iE6 += gl5.a.i(40, nh5Var10.computeSize());
            }
            String str8 = this.S;
            return str8 != null ? iE6 + gl5.a.j(41, str8) : iE6;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f397732f.clear();
            linkedList2.clear();
            this.f397742s.clear();
            this.f397745v.clear();
            linkedList.clear();
            this.f397729J.clear();
            this.N.clear();
            this.Q.clear();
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
        dx5 dx5Var = (dx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    dx5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var11 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var11.b(bArr3);
                    }
                    dx5Var.f397730d = nh5Var11;
                }
                return 0;
            case 3:
                dx5Var.f397731e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var.b(bArr4);
                    }
                    dx5Var.f397732f.add(oh5Var);
                }
                return 0;
            case 5:
                dx5Var.f397733g = aVar3.g(iIntValue);
                return 0;
            case 6:
                dx5Var.f397734h = aVar3.g(iIntValue);
                return 0;
            case 7:
                dx5Var.f397735i = aVar3.k(iIntValue);
                return 0;
            case 8:
                dx5Var.f397736m = aVar3.g(iIntValue);
                return 0;
            case 9:
                dx5Var.f397737n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    gw5 gw5Var = new gw5();
                    if (bArr5 != null && bArr5.length > 0) {
                        gw5Var.parseFrom(bArr5);
                    }
                    dx5Var.f397738o.add(gw5Var);
                }
                return 0;
            case 11:
                dx5Var.f397739p = aVar3.g(iIntValue);
                return 0;
            case 12:
                dx5Var.f397740q = aVar3.i(iIntValue);
                return 0;
            case 13:
                dx5Var.f397741r = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    oh5 oh5Var2 = new oh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh5Var2.b(bArr6);
                    }
                    dx5Var.f397742s.add(oh5Var2);
                }
                return 0;
            case 15:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    wc6 wc6Var3 = new wc6();
                    if (bArr7 != null && bArr7.length > 0) {
                        wc6Var3.parseFrom(bArr7);
                    }
                    dx5Var.f397743t = wc6Var3;
                }
                return 0;
            case 16:
                dx5Var.f397744u = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    oh5 oh5Var3 = new oh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        oh5Var3.b(bArr8);
                    }
                    dx5Var.f397745v.add(oh5Var3);
                }
                return 0;
            case 18:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    ax5 ax5Var3 = new ax5();
                    if (bArr9 != null && bArr9.length > 0) {
                        ax5Var3.parseFrom(bArr9);
                    }
                    dx5Var.f397746w = ax5Var3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    cx5 cx5Var3 = new cx5();
                    if (bArr10 != null && bArr10.length > 0) {
                        cx5Var3.parseFrom(bArr10);
                    }
                    dx5Var.f397747x = cx5Var3;
                }
                return 0;
            case 20:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    hx5 hx5Var3 = new hx5();
                    if (bArr11 != null && bArr11.length > 0) {
                        hx5Var3.parseFrom(bArr11);
                    }
                    dx5Var.f397748y = hx5Var3;
                }
                return 0;
            case 21:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    nh5 nh5Var12 = new nh5();
                    if (bArr12 != null && bArr12.length > 0) {
                        nh5Var12.b(bArr12);
                    }
                    dx5Var.f397749z = nh5Var12;
                }
                return 0;
            case 22:
                dx5Var.A = aVar3.k(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    uq uqVar3 = new uq();
                    if (bArr13 != null && bArr13.length > 0) {
                        uqVar3.parseFrom(bArr13);
                    }
                    dx5Var.B = uqVar3;
                }
                return 0;
            case 24:
                dx5Var.C = aVar3.g(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    o84 o84Var = new o84();
                    if (bArr14 != null && bArr14.length > 0) {
                        o84Var.parseFrom(bArr14);
                    }
                    dx5Var.D.add(o84Var);
                }
                return 0;
            case 26:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    yu5 yu5Var3 = new yu5();
                    if (bArr15 != null && bArr15.length > 0) {
                        yu5Var3.parseFrom(bArr15);
                    }
                    dx5Var.E = yu5Var3;
                }
                return 0;
            case 27:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    nh5 nh5Var13 = new nh5();
                    if (bArr16 != null && bArr16.length > 0) {
                        nh5Var13.b(bArr16);
                    }
                    dx5Var.F = nh5Var13;
                }
                return 0;
            case 28:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ16.get(i57);
                    nh5 nh5Var14 = new nh5();
                    if (bArr17 != null && bArr17.length > 0) {
                        nh5Var14.b(bArr17);
                    }
                    dx5Var.G = nh5Var14;
                }
                return 0;
            case 29:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ17.get(i58);
                    xp4 xp4Var3 = new xp4();
                    if (bArr18 != null && bArr18.length > 0) {
                        xp4Var3.parseFrom(bArr18);
                    }
                    dx5Var.H = xp4Var3;
                }
                return 0;
            case 30:
            case 31:
            default:
                return -1;
            case 32:
                dx5Var.I = aVar3.g(iIntValue);
                return 0;
            case 33:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ18.get(i59);
                    oh5 oh5Var4 = new oh5();
                    if (bArr19 != null && bArr19.length > 0) {
                        oh5Var4.b(bArr19);
                    }
                    dx5Var.f397729J.add(oh5Var4);
                }
                return 0;
            case 34:
                dx5Var.K = aVar3.k(iIntValue);
                return 0;
            case 35:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ19.get(i66);
                    wv5 wv5Var3 = new wv5();
                    if (bArr20 != null && bArr20.length > 0) {
                        wv5Var3.parseFrom(bArr20);
                    }
                    dx5Var.L = wv5Var3;
                }
                return 0;
            case 36:
                dx5Var.M = aVar3.g(iIntValue);
                return 0;
            case 37:
                byte[] bArr21 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr21, 0, bArr21.length);
                LinkedList linkedList3 = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList3.add(Integer.valueOf(aVar4.f()));
                }
                dx5Var.N = linkedList3;
                return 0;
            case 38:
                dx5Var.P = aVar3.g(iIntValue);
                return 0;
            case 39:
                byte[] bArr22 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar5 = new jl5.a(bArr22, 0, bArr22.length);
                LinkedList linkedList4 = new LinkedList();
                while (aVar5.f280927c < aVar5.f280926b) {
                    linkedList4.add(Integer.valueOf(aVar5.f()));
                }
                dx5Var.Q = linkedList4;
                return 0;
            case 40:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i67 = 0; i67 < size20; i67++) {
                    byte[] bArr23 = (byte[]) linkedListJ20.get(i67);
                    nh5 nh5Var15 = new nh5();
                    if (bArr23 != null && bArr23.length > 0) {
                        nh5Var15.b(bArr23);
                    }
                    dx5Var.R = nh5Var15;
                }
                return 0;
            case 41:
                dx5Var.S = aVar3.k(iIntValue);
                return 0;
        }
    }
}
