package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ux extends com.tencent.mm.protobuf.f {
    public oz A;
    public boolean B;
    public int C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f245142J;
    public String K;
    public String L;
    public int M;
    public String N;
    public a20 Q;
    public String R;
    public long S;
    public ny T;
    public e10 U;
    public l00 V;

    /* renamed from: d, reason: collision with root package name */
    public boolean f245143d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245144e;

    /* renamed from: f, reason: collision with root package name */
    public int f245145f;

    /* renamed from: g, reason: collision with root package name */
    public int f245146g;

    /* renamed from: h, reason: collision with root package name */
    public int f245147h;

    /* renamed from: i, reason: collision with root package name */
    public int f245148i;

    /* renamed from: m, reason: collision with root package name */
    public int f245149m;

    /* renamed from: n, reason: collision with root package name */
    public int f245150n;

    /* renamed from: q, reason: collision with root package name */
    public long f245153q;

    /* renamed from: s, reason: collision with root package name */
    public String f245155s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f245156t;

    /* renamed from: u, reason: collision with root package name */
    public yx f245157u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f245158v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f245159w;

    /* renamed from: x, reason: collision with root package name */
    public wy f245160x;

    /* renamed from: z, reason: collision with root package name */
    public String f245162z;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f245151o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f245152p = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f245154r = new LinkedList();

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f245161y = new LinkedList();
    public final LinkedList P = new LinkedList();
    public final ArrayMap W = new ArrayMap();

    static {
        new ux();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ux parseFrom(byte[] bArr) {
        return (ux) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ux)) {
            return false;
        }
        ux uxVar = (ux) fVar;
        return oy0.f.a(Boolean.valueOf(this.f245143d), Boolean.valueOf(uxVar.f245143d)) && oy0.f.a(Boolean.valueOf(this.f245144e), Boolean.valueOf(uxVar.f245144e)) && oy0.f.a(Integer.valueOf(this.f245145f), Integer.valueOf(uxVar.f245145f)) && oy0.f.a(Integer.valueOf(this.f245146g), Integer.valueOf(uxVar.f245146g)) && oy0.f.a(Integer.valueOf(this.f245147h), Integer.valueOf(uxVar.f245147h)) && oy0.f.a(Integer.valueOf(this.f245148i), Integer.valueOf(uxVar.f245148i)) && oy0.f.a(Integer.valueOf(this.f245149m), Integer.valueOf(uxVar.f245149m)) && oy0.f.a(Integer.valueOf(this.f245150n), Integer.valueOf(uxVar.f245150n)) && oy0.f.a(this.f245151o, uxVar.f245151o) && oy0.f.a(this.f245152p, uxVar.f245152p) && oy0.f.a(Long.valueOf(this.f245153q), Long.valueOf(uxVar.f245153q)) && oy0.f.a(this.f245154r, uxVar.f245154r) && oy0.f.a(this.f245155s, uxVar.f245155s) && oy0.f.a(Boolean.valueOf(this.f245156t), Boolean.valueOf(uxVar.f245156t)) && oy0.f.a(this.f245157u, uxVar.f245157u) && oy0.f.a(Boolean.valueOf(this.f245158v), Boolean.valueOf(uxVar.f245158v)) && oy0.f.a(Boolean.valueOf(this.f245159w), Boolean.valueOf(uxVar.f245159w)) && oy0.f.a(this.f245160x, uxVar.f245160x) && oy0.f.a(this.f245161y, uxVar.f245161y) && oy0.f.a(this.f245162z, uxVar.f245162z) && oy0.f.a(this.A, uxVar.A) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(uxVar.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(uxVar.C)) && oy0.f.a(this.D, uxVar.D) && oy0.f.a(this.E, uxVar.E) && oy0.f.a(this.F, uxVar.F) && oy0.f.a(this.G, uxVar.G) && oy0.f.a(this.H, uxVar.H) && oy0.f.a(this.I, uxVar.I) && oy0.f.a(this.f245142J, uxVar.f245142J) && oy0.f.a(this.K, uxVar.K) && oy0.f.a(this.L, uxVar.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(uxVar.M)) && oy0.f.a(this.N, uxVar.N) && oy0.f.a(this.P, uxVar.P) && oy0.f.a(this.Q, uxVar.Q) && oy0.f.a(this.R, uxVar.R) && oy0.f.a(Long.valueOf(this.S), Long.valueOf(uxVar.S)) && oy0.f.a(this.T, uxVar.T) && oy0.f.a(this.U, uxVar.U) && oy0.f.a(this.V, uxVar.V);
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.W.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ux();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(2)) {
                aVar.a(2, this.f245143d);
            }
            if (hasFieldNumber(8)) {
                aVar.a(8, this.f245144e);
            }
            if (hasFieldNumber(3)) {
                aVar.e(3, this.f245145f);
            }
            if (hasFieldNumber(4)) {
                aVar.e(4, this.f245146g);
            }
            if (hasFieldNumber(5)) {
                aVar.e(5, this.f245147h);
            }
            if (hasFieldNumber(6)) {
                aVar.e(6, this.f245148i);
            }
            if (hasFieldNumber(7)) {
                aVar.e(7, this.f245149m);
            }
            if (hasFieldNumber(9)) {
                aVar.e(9, this.f245150n);
            }
            aVar.g(10, 8, this.f245151o);
            aVar.g(11, 8, this.f245152p);
            if (hasFieldNumber(12)) {
                aVar.h(12, this.f245153q);
            }
            aVar.g(14, 8, this.f245154r);
            if (this.f245155s != null && hasFieldNumber(17)) {
                aVar.j(17, this.f245155s);
            }
            if (hasFieldNumber(20)) {
                aVar.a(20, this.f245156t);
            }
            if (this.f245157u != null && hasFieldNumber(21)) {
                aVar.i(21, this.f245157u.computeSize());
                this.f245157u.writeFields(aVar);
            }
            if (hasFieldNumber(22)) {
                aVar.a(22, this.f245158v);
            }
            if (hasFieldNumber(23)) {
                aVar.a(23, this.f245159w);
            }
            if (this.f245160x != null && hasFieldNumber(15)) {
                aVar.i(15, this.f245160x.computeSize());
                this.f245160x.writeFields(aVar);
            }
            aVar.g(13, 8, this.f245161y);
            if (this.f245162z != null && hasFieldNumber(16)) {
                aVar.j(16, this.f245162z);
            }
            if (this.A != null && hasFieldNumber(19)) {
                aVar.i(19, this.A.computeSize());
                this.A.writeFields(aVar);
            }
            if (hasFieldNumber(18)) {
                aVar.a(18, this.B);
            }
            if (hasFieldNumber(103)) {
                aVar.e(103, this.C);
            }
            if (this.D != null && hasFieldNumber(101)) {
                aVar.j(101, this.D);
            }
            if (this.E != null && hasFieldNumber(102)) {
                aVar.j(102, this.E);
            }
            if (this.F != null && hasFieldNumber(104)) {
                aVar.j(104, this.F);
            }
            if (this.G != null && hasFieldNumber(105)) {
                aVar.j(105, this.G);
            }
            if (this.H != null && hasFieldNumber(201)) {
                aVar.j(201, this.H);
            }
            if (this.I != null && hasFieldNumber(203)) {
                aVar.j(203, this.I);
            }
            if (this.f245142J != null && hasFieldNumber(204)) {
                aVar.j(204, this.f245142J);
            }
            if (this.K != null && hasFieldNumber(205)) {
                aVar.j(205, this.K);
            }
            if (this.L != null && hasFieldNumber(206)) {
                aVar.j(206, this.L);
            }
            if (hasFieldNumber(301)) {
                aVar.e(301, this.M);
            }
            if (this.N != null && hasFieldNumber(302)) {
                aVar.j(302, this.N);
            }
            aVar.g(303, 8, this.P);
            if (this.Q != null && hasFieldNumber(304)) {
                aVar.i(304, this.Q.computeSize());
                this.Q.writeFields(aVar);
            }
            if (this.R != null && hasFieldNumber(401)) {
                aVar.j(401, this.R);
            }
            if (hasFieldNumber(501)) {
                aVar.h(501, this.S);
            }
            if (this.T != null && hasFieldNumber(601)) {
                aVar.i(601, this.T.computeSize());
                this.T.writeFields(aVar);
            }
            if (this.U != null && hasFieldNumber(602)) {
                aVar.i(602, this.U.computeSize());
                this.U.writeFields(aVar);
            }
            if (this.V != null && hasFieldNumber(701)) {
                aVar.i(701, this.V.computeSize());
                this.V.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = hasFieldNumber(2) ? gl5.a.a(2, this.f245143d) + 0 : 0;
            if (hasFieldNumber(8)) {
                iA += gl5.a.a(8, this.f245144e);
            }
            if (hasFieldNumber(3)) {
                iA += gl5.a.e(3, this.f245145f);
            }
            if (hasFieldNumber(4)) {
                iA += gl5.a.e(4, this.f245146g);
            }
            if (hasFieldNumber(5)) {
                iA += gl5.a.e(5, this.f245147h);
            }
            if (hasFieldNumber(6)) {
                iA += gl5.a.e(6, this.f245148i);
            }
            if (hasFieldNumber(7)) {
                iA += gl5.a.e(7, this.f245149m);
            }
            if (hasFieldNumber(9)) {
                iA += gl5.a.e(9, this.f245150n);
            }
            int iG = iA + gl5.a.g(10, 8, this.f245151o) + gl5.a.g(11, 8, this.f245152p);
            if (hasFieldNumber(12)) {
                iG += gl5.a.h(12, this.f245153q);
            }
            int iG2 = iG + gl5.a.g(14, 8, this.f245154r);
            if (this.f245155s != null && hasFieldNumber(17)) {
                iG2 += gl5.a.j(17, this.f245155s);
            }
            if (hasFieldNumber(20)) {
                iG2 += gl5.a.a(20, this.f245156t);
            }
            if (this.f245157u != null && hasFieldNumber(21)) {
                iG2 += gl5.a.i(21, this.f245157u.computeSize());
            }
            if (hasFieldNumber(22)) {
                iG2 += gl5.a.a(22, this.f245158v);
            }
            if (hasFieldNumber(23)) {
                iG2 += gl5.a.a(23, this.f245159w);
            }
            if (this.f245160x != null && hasFieldNumber(15)) {
                iG2 += gl5.a.i(15, this.f245160x.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(13, 8, this.f245161y);
            if (this.f245162z != null && hasFieldNumber(16)) {
                iG3 += gl5.a.j(16, this.f245162z);
            }
            if (this.A != null && hasFieldNumber(19)) {
                iG3 += gl5.a.i(19, this.A.computeSize());
            }
            if (hasFieldNumber(18)) {
                iG3 += gl5.a.a(18, this.B);
            }
            if (hasFieldNumber(103)) {
                iG3 += gl5.a.e(103, this.C);
            }
            if (this.D != null && hasFieldNumber(101)) {
                iG3 += gl5.a.j(101, this.D);
            }
            if (this.E != null && hasFieldNumber(102)) {
                iG3 += gl5.a.j(102, this.E);
            }
            if (this.F != null && hasFieldNumber(104)) {
                iG3 += gl5.a.j(104, this.F);
            }
            if (this.G != null && hasFieldNumber(105)) {
                iG3 += gl5.a.j(105, this.G);
            }
            if (this.H != null && hasFieldNumber(201)) {
                iG3 += gl5.a.j(201, this.H);
            }
            if (this.I != null && hasFieldNumber(203)) {
                iG3 += gl5.a.j(203, this.I);
            }
            if (this.f245142J != null && hasFieldNumber(204)) {
                iG3 += gl5.a.j(204, this.f245142J);
            }
            if (this.K != null && hasFieldNumber(205)) {
                iG3 += gl5.a.j(205, this.K);
            }
            if (this.L != null && hasFieldNumber(206)) {
                iG3 += gl5.a.j(206, this.L);
            }
            if (hasFieldNumber(301)) {
                iG3 += gl5.a.e(301, this.M);
            }
            if (this.N != null && hasFieldNumber(302)) {
                iG3 += gl5.a.j(302, this.N);
            }
            int iG4 = iG3 + gl5.a.g(303, 8, this.P);
            if (this.Q != null && hasFieldNumber(304)) {
                iG4 += gl5.a.i(304, this.Q.computeSize());
            }
            if (this.R != null && hasFieldNumber(401)) {
                iG4 += gl5.a.j(401, this.R);
            }
            if (hasFieldNumber(501)) {
                iG4 += gl5.a.h(501, this.S);
            }
            if (this.T != null && hasFieldNumber(601)) {
                iG4 += gl5.a.i(601, this.T.computeSize());
            }
            if (this.U != null && hasFieldNumber(602)) {
                iG4 += gl5.a.i(602, this.U.computeSize());
            }
            return (this.V == null || !hasFieldNumber(701)) ? iG4 : iG4 + gl5.a.i(701, this.V.computeSize());
        }
        if (i16 == 2) {
            this.f245151o.clear();
            this.f245152p.clear();
            this.f245154r.clear();
            this.f245161y.clear();
            this.P.clear();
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
        ArrayMap arrayMap = this.W;
        if (iIntValue == 201) {
            this.H = aVar3.k(iIntValue);
            arrayMap.put(201, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 401) {
            this.R = aVar3.k(iIntValue);
            arrayMap.put(401, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 501) {
            this.S = aVar3.i(iIntValue);
            arrayMap.put(501, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 701) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                l00 l00Var = new l00();
                if (bArr != null && bArr.length > 0) {
                    l00Var.parseFrom(bArr);
                }
                this.V = l00Var;
            }
            arrayMap.put(701, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 601) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                ny nyVar = new ny();
                if (bArr2 != null && bArr2.length > 0) {
                    nyVar.parseFrom(bArr2);
                }
                this.T = nyVar;
            }
            arrayMap.put(601, Boolean.TRUE);
            return 0;
        }
        if (iIntValue == 602) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                e10 e10Var = new e10();
                if (bArr3 != null && bArr3.length > 0) {
                    e10Var.parseFrom(bArr3);
                }
                this.U = e10Var;
            }
            arrayMap.put(602, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 2:
                this.f245143d = aVar3.c(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f245145f = aVar3.g(iIntValue);
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f245146g = aVar3.g(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                this.f245147h = aVar3.g(iIntValue);
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                this.f245148i = aVar3.g(iIntValue);
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            case 7:
                this.f245149m = aVar3.g(iIntValue);
                arrayMap.put(7, Boolean.TRUE);
                return 0;
            case 8:
                this.f245144e = aVar3.c(iIntValue);
                arrayMap.put(8, Boolean.TRUE);
                return 0;
            case 9:
                this.f245150n = aVar3.g(iIntValue);
                arrayMap.put(9, Boolean.TRUE);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    e30 e30Var = new e30();
                    if (bArr4 != null && bArr4.length > 0) {
                        e30Var.parseFrom(bArr4);
                    }
                    this.f245151o.add(e30Var);
                }
                arrayMap.put(10, Boolean.TRUE);
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    vx vxVar = new vx();
                    if (bArr5 != null && bArr5.length > 0) {
                        vxVar.parseFrom(bArr5);
                    }
                    this.f245152p.add(vxVar);
                }
                arrayMap.put(11, Boolean.TRUE);
                return 0;
            case 12:
                this.f245153q = aVar3.i(iIntValue);
                arrayMap.put(12, Boolean.TRUE);
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    g10 g10Var = new g10();
                    if (bArr6 != null && bArr6.length > 0) {
                        g10Var.parseFrom(bArr6);
                    }
                    this.f245161y.add(g10Var);
                }
                arrayMap.put(13, Boolean.TRUE);
                return 0;
            case 14:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    e30 e30Var2 = new e30();
                    if (bArr7 != null && bArr7.length > 0) {
                        e30Var2.parseFrom(bArr7);
                    }
                    this.f245154r.add(e30Var2);
                }
                arrayMap.put(14, Boolean.TRUE);
                return 0;
            case 15:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    wy wyVar = new wy();
                    if (bArr8 != null && bArr8.length > 0) {
                        wyVar.parseFrom(bArr8);
                    }
                    this.f245160x = wyVar;
                }
                arrayMap.put(15, Boolean.TRUE);
                return 0;
            case 16:
                this.f245162z = aVar3.k(iIntValue);
                arrayMap.put(16, Boolean.TRUE);
                return 0;
            case 17:
                this.f245155s = aVar3.k(iIntValue);
                arrayMap.put(17, Boolean.TRUE);
                return 0;
            case 18:
                this.B = aVar3.c(iIntValue);
                arrayMap.put(18, Boolean.TRUE);
                return 0;
            case 19:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    oz ozVar = new oz();
                    if (bArr9 != null && bArr9.length > 0) {
                        ozVar.parseFrom(bArr9);
                    }
                    this.A = ozVar;
                }
                arrayMap.put(19, Boolean.TRUE);
                return 0;
            case 20:
                this.f245156t = aVar3.c(iIntValue);
                arrayMap.put(20, Boolean.TRUE);
                return 0;
            case 21:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    yx yxVar = new yx();
                    if (bArr10 != null && bArr10.length > 0) {
                        yxVar.parseFrom(bArr10);
                    }
                    this.f245157u = yxVar;
                }
                arrayMap.put(21, Boolean.TRUE);
                return 0;
            case 22:
                this.f245158v = aVar3.c(iIntValue);
                arrayMap.put(22, Boolean.TRUE);
                return 0;
            case 23:
                this.f245159w = aVar3.c(iIntValue);
                arrayMap.put(23, Boolean.TRUE);
                return 0;
            default:
                switch (iIntValue) {
                    case 101:
                        this.D = aVar3.k(iIntValue);
                        arrayMap.put(101, Boolean.TRUE);
                        return 0;
                    case 102:
                        this.E = aVar3.k(iIntValue);
                        arrayMap.put(102, Boolean.TRUE);
                        return 0;
                    case 103:
                        this.C = aVar3.g(iIntValue);
                        arrayMap.put(103, Boolean.TRUE);
                        return 0;
                    case 104:
                        this.F = aVar3.k(iIntValue);
                        arrayMap.put(104, Boolean.TRUE);
                        return 0;
                    case 105:
                        this.G = aVar3.k(iIntValue);
                        arrayMap.put(105, Boolean.TRUE);
                        return 0;
                    default:
                        switch (iIntValue) {
                            case 203:
                                this.I = aVar3.k(iIntValue);
                                arrayMap.put(203, Boolean.TRUE);
                                return 0;
                            case 204:
                                this.f245142J = aVar3.k(iIntValue);
                                arrayMap.put(204, Boolean.TRUE);
                                return 0;
                            case 205:
                                this.K = aVar3.k(iIntValue);
                                arrayMap.put(205, Boolean.TRUE);
                                return 0;
                            case 206:
                                this.L = aVar3.k(iIntValue);
                                arrayMap.put(206, Boolean.TRUE);
                                return 0;
                            default:
                                switch (iIntValue) {
                                    case 301:
                                        this.M = aVar3.g(iIntValue);
                                        arrayMap.put(301, Boolean.TRUE);
                                        return 0;
                                    case 302:
                                        this.N = aVar3.k(iIntValue);
                                        arrayMap.put(302, Boolean.TRUE);
                                        return 0;
                                    case 303:
                                        LinkedList linkedListJ11 = aVar3.j(iIntValue);
                                        int size11 = linkedListJ11.size();
                                        for (int i39 = 0; i39 < size11; i39++) {
                                            byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                                            b20 b20Var = new b20();
                                            if (bArr11 != null && bArr11.length > 0) {
                                                b20Var.parseFrom(bArr11);
                                            }
                                            this.P.add(b20Var);
                                        }
                                        arrayMap.put(303, Boolean.TRUE);
                                        return 0;
                                    case 304:
                                        LinkedList linkedListJ12 = aVar3.j(iIntValue);
                                        int size12 = linkedListJ12.size();
                                        for (int i46 = 0; i46 < size12; i46++) {
                                            byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                                            a20 a20Var = new a20();
                                            if (bArr12 != null && bArr12.length > 0) {
                                                a20Var.parseFrom(bArr12);
                                            }
                                            this.Q = a20Var;
                                        }
                                        arrayMap.put(304, Boolean.TRUE);
                                        return 0;
                                    default:
                                        return -1;
                                }
                        }
                }
        }
    }
}
