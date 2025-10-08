package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fi extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public int C;
    public int D;
    public String E;
    public int F;
    public float G;
    public float H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f239984J;
    public com.tencent.mm.protobuf.g K;
    public String L;
    public int M;
    public int N;

    /* renamed from: d, reason: collision with root package name */
    public long f239985d;

    /* renamed from: e, reason: collision with root package name */
    public int f239986e;

    /* renamed from: f, reason: collision with root package name */
    public int f239987f;

    /* renamed from: g, reason: collision with root package name */
    public int f239988g;

    /* renamed from: h, reason: collision with root package name */
    public int f239989h;

    /* renamed from: i, reason: collision with root package name */
    public int f239990i;

    /* renamed from: m, reason: collision with root package name */
    public int f239991m;

    /* renamed from: n, reason: collision with root package name */
    public int f239992n;

    /* renamed from: o, reason: collision with root package name */
    public int f239993o;

    /* renamed from: p, reason: collision with root package name */
    public int f239994p;

    /* renamed from: q, reason: collision with root package name */
    public int f239995q;

    /* renamed from: r, reason: collision with root package name */
    public int f239996r;

    /* renamed from: s, reason: collision with root package name */
    public int f239997s;

    /* renamed from: t, reason: collision with root package name */
    public int f239998t;

    /* renamed from: u, reason: collision with root package name */
    public int f239999u;

    /* renamed from: v, reason: collision with root package name */
    public int f240000v;

    /* renamed from: w, reason: collision with root package name */
    public int f240001w;

    /* renamed from: x, reason: collision with root package name */
    public int f240002x;

    /* renamed from: z, reason: collision with root package name */
    public int f240004z;

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f240003y = new LinkedList();
    public final ArrayMap P = new ArrayMap();

    static {
        new fi();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fi parseFrom(byte[] bArr) {
        return (fi) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fi)) {
            return false;
        }
        fi fiVar = (fi) fVar;
        return oy0.f.a(Long.valueOf(this.f239985d), Long.valueOf(fiVar.f239985d)) && oy0.f.a(Integer.valueOf(this.f239986e), Integer.valueOf(fiVar.f239986e)) && oy0.f.a(Integer.valueOf(this.f239987f), Integer.valueOf(fiVar.f239987f)) && oy0.f.a(Integer.valueOf(this.f239988g), Integer.valueOf(fiVar.f239988g)) && oy0.f.a(Integer.valueOf(this.f239989h), Integer.valueOf(fiVar.f239989h)) && oy0.f.a(Integer.valueOf(this.f239990i), Integer.valueOf(fiVar.f239990i)) && oy0.f.a(Integer.valueOf(this.f239991m), Integer.valueOf(fiVar.f239991m)) && oy0.f.a(Integer.valueOf(this.f239992n), Integer.valueOf(fiVar.f239992n)) && oy0.f.a(Integer.valueOf(this.f239993o), Integer.valueOf(fiVar.f239993o)) && oy0.f.a(Integer.valueOf(this.f239994p), Integer.valueOf(fiVar.f239994p)) && oy0.f.a(Integer.valueOf(this.f239995q), Integer.valueOf(fiVar.f239995q)) && oy0.f.a(Integer.valueOf(this.f239996r), Integer.valueOf(fiVar.f239996r)) && oy0.f.a(Integer.valueOf(this.f239997s), Integer.valueOf(fiVar.f239997s)) && oy0.f.a(Integer.valueOf(this.f239998t), Integer.valueOf(fiVar.f239998t)) && oy0.f.a(Integer.valueOf(this.f239999u), Integer.valueOf(fiVar.f239999u)) && oy0.f.a(Integer.valueOf(this.f240000v), Integer.valueOf(fiVar.f240000v)) && oy0.f.a(Integer.valueOf(this.f240001w), Integer.valueOf(fiVar.f240001w)) && oy0.f.a(Integer.valueOf(this.f240002x), Integer.valueOf(fiVar.f240002x)) && oy0.f.a(this.f240003y, fiVar.f240003y) && oy0.f.a(Integer.valueOf(this.f240004z), Integer.valueOf(fiVar.f240004z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(fiVar.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(fiVar.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(fiVar.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(fiVar.D)) && oy0.f.a(this.E, fiVar.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(fiVar.F)) && oy0.f.a(Float.valueOf(this.G), Float.valueOf(fiVar.G)) && oy0.f.a(Float.valueOf(this.H), Float.valueOf(fiVar.H)) && oy0.f.a(Float.valueOf(this.I), Float.valueOf(fiVar.I)) && oy0.f.a(Float.valueOf(this.f239984J), Float.valueOf(fiVar.f239984J)) && oy0.f.a(this.K, fiVar.K) && oy0.f.a(this.L, fiVar.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(fiVar.M)) && oy0.f.a(Integer.valueOf(this.N), Integer.valueOf(fiVar.N));
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.P.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fi();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (hasFieldNumber(1)) {
                aVar.h(1, this.f239985d);
            }
            if (hasFieldNumber(2)) {
                aVar.e(2, this.f239986e);
            }
            if (hasFieldNumber(3)) {
                aVar.e(3, this.f239987f);
            }
            if (hasFieldNumber(4)) {
                aVar.e(4, this.f239988g);
            }
            if (hasFieldNumber(5)) {
                aVar.e(5, this.f239989h);
            }
            if (hasFieldNumber(6)) {
                aVar.e(6, this.f239990i);
            }
            if (hasFieldNumber(7)) {
                aVar.e(7, this.f239991m);
            }
            if (hasFieldNumber(8)) {
                aVar.e(8, this.f239992n);
            }
            if (hasFieldNumber(9)) {
                aVar.e(9, this.f239993o);
            }
            if (hasFieldNumber(10)) {
                aVar.e(10, this.f239994p);
            }
            if (hasFieldNumber(11)) {
                aVar.e(11, this.f239995q);
            }
            if (hasFieldNumber(12)) {
                aVar.e(12, this.f239996r);
            }
            if (hasFieldNumber(13)) {
                aVar.e(13, this.f239997s);
            }
            if (hasFieldNumber(14)) {
                aVar.e(14, this.f239998t);
            }
            if (hasFieldNumber(15)) {
                aVar.e(15, this.f239999u);
            }
            if (hasFieldNumber(16)) {
                aVar.e(16, this.f240000v);
            }
            if (hasFieldNumber(17)) {
                aVar.e(17, this.f240001w);
            }
            if (hasFieldNumber(18)) {
                aVar.e(18, this.f240002x);
            }
            aVar.g(19, 8, this.f240003y);
            if (hasFieldNumber(20)) {
                aVar.e(20, this.f240004z);
            }
            if (hasFieldNumber(21)) {
                aVar.e(21, this.A);
            }
            if (hasFieldNumber(22)) {
                aVar.e(22, this.B);
            }
            if (hasFieldNumber(23)) {
                aVar.e(23, this.C);
            }
            if (hasFieldNumber(24)) {
                aVar.e(24, this.D);
            }
            if (this.E != null && hasFieldNumber(25)) {
                aVar.j(25, this.E);
            }
            if (hasFieldNumber(26)) {
                aVar.e(26, this.F);
            }
            if (hasFieldNumber(27)) {
                aVar.d(27, this.G);
            }
            if (hasFieldNumber(28)) {
                aVar.d(28, this.H);
            }
            if (hasFieldNumber(29)) {
                aVar.d(29, this.I);
            }
            if (hasFieldNumber(30)) {
                aVar.d(30, this.f239984J);
            }
            if (this.K != null && hasFieldNumber(31)) {
                aVar.b(31, this.K);
            }
            if (this.L != null && hasFieldNumber(32)) {
                aVar.j(32, this.L);
            }
            if (hasFieldNumber(33)) {
                aVar.e(33, this.M);
            }
            if (hasFieldNumber(999)) {
                aVar.e(999, this.N);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = hasFieldNumber(1) ? gl5.a.h(1, this.f239985d) + 0 : 0;
            if (hasFieldNumber(2)) {
                iH += gl5.a.e(2, this.f239986e);
            }
            if (hasFieldNumber(3)) {
                iH += gl5.a.e(3, this.f239987f);
            }
            if (hasFieldNumber(4)) {
                iH += gl5.a.e(4, this.f239988g);
            }
            if (hasFieldNumber(5)) {
                iH += gl5.a.e(5, this.f239989h);
            }
            if (hasFieldNumber(6)) {
                iH += gl5.a.e(6, this.f239990i);
            }
            if (hasFieldNumber(7)) {
                iH += gl5.a.e(7, this.f239991m);
            }
            if (hasFieldNumber(8)) {
                iH += gl5.a.e(8, this.f239992n);
            }
            if (hasFieldNumber(9)) {
                iH += gl5.a.e(9, this.f239993o);
            }
            if (hasFieldNumber(10)) {
                iH += gl5.a.e(10, this.f239994p);
            }
            if (hasFieldNumber(11)) {
                iH += gl5.a.e(11, this.f239995q);
            }
            if (hasFieldNumber(12)) {
                iH += gl5.a.e(12, this.f239996r);
            }
            if (hasFieldNumber(13)) {
                iH += gl5.a.e(13, this.f239997s);
            }
            if (hasFieldNumber(14)) {
                iH += gl5.a.e(14, this.f239998t);
            }
            if (hasFieldNumber(15)) {
                iH += gl5.a.e(15, this.f239999u);
            }
            if (hasFieldNumber(16)) {
                iH += gl5.a.e(16, this.f240000v);
            }
            if (hasFieldNumber(17)) {
                iH += gl5.a.e(17, this.f240001w);
            }
            if (hasFieldNumber(18)) {
                iH += gl5.a.e(18, this.f240002x);
            }
            int iG = iH + gl5.a.g(19, 8, this.f240003y);
            if (hasFieldNumber(20)) {
                iG += gl5.a.e(20, this.f240004z);
            }
            if (hasFieldNumber(21)) {
                iG += gl5.a.e(21, this.A);
            }
            if (hasFieldNumber(22)) {
                iG += gl5.a.e(22, this.B);
            }
            if (hasFieldNumber(23)) {
                iG += gl5.a.e(23, this.C);
            }
            if (hasFieldNumber(24)) {
                iG += gl5.a.e(24, this.D);
            }
            if (this.E != null && hasFieldNumber(25)) {
                iG += gl5.a.j(25, this.E);
            }
            if (hasFieldNumber(26)) {
                iG += gl5.a.e(26, this.F);
            }
            if (hasFieldNumber(27)) {
                iG += gl5.a.d(27, this.G);
            }
            if (hasFieldNumber(28)) {
                iG += gl5.a.d(28, this.H);
            }
            if (hasFieldNumber(29)) {
                iG += gl5.a.d(29, this.I);
            }
            if (hasFieldNumber(30)) {
                iG += gl5.a.d(30, this.f239984J);
            }
            if (this.K != null && hasFieldNumber(31)) {
                iG += gl5.a.b(31, this.K);
            }
            if (this.L != null && hasFieldNumber(32)) {
                iG += gl5.a.j(32, this.L);
            }
            if (hasFieldNumber(33)) {
                iG += gl5.a.e(33, this.M);
            }
            return hasFieldNumber(999) ? iG + gl5.a.e(999, this.N) : iG;
        }
        if (i16 == 2) {
            this.f240003y.clear();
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
        ArrayMap arrayMap = this.P;
        if (iIntValue == 999) {
            this.N = aVar3.g(iIntValue);
            arrayMap.put(999, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f239985d = aVar3.i(iIntValue);
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f239986e = aVar3.g(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f239987f = aVar3.g(iIntValue);
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f239988g = aVar3.g(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                this.f239989h = aVar3.g(iIntValue);
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                this.f239990i = aVar3.g(iIntValue);
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            case 7:
                this.f239991m = aVar3.g(iIntValue);
                arrayMap.put(7, Boolean.TRUE);
                return 0;
            case 8:
                this.f239992n = aVar3.g(iIntValue);
                arrayMap.put(8, Boolean.TRUE);
                return 0;
            case 9:
                this.f239993o = aVar3.g(iIntValue);
                arrayMap.put(9, Boolean.TRUE);
                return 0;
            case 10:
                this.f239994p = aVar3.g(iIntValue);
                arrayMap.put(10, Boolean.TRUE);
                return 0;
            case 11:
                this.f239995q = aVar3.g(iIntValue);
                arrayMap.put(11, Boolean.TRUE);
                return 0;
            case 12:
                this.f239996r = aVar3.g(iIntValue);
                arrayMap.put(12, Boolean.TRUE);
                return 0;
            case 13:
                this.f239997s = aVar3.g(iIntValue);
                arrayMap.put(13, Boolean.TRUE);
                return 0;
            case 14:
                this.f239998t = aVar3.g(iIntValue);
                arrayMap.put(14, Boolean.TRUE);
                return 0;
            case 15:
                this.f239999u = aVar3.g(iIntValue);
                arrayMap.put(15, Boolean.TRUE);
                return 0;
            case 16:
                this.f240000v = aVar3.g(iIntValue);
                arrayMap.put(16, Boolean.TRUE);
                return 0;
            case 17:
                this.f240001w = aVar3.g(iIntValue);
                arrayMap.put(17, Boolean.TRUE);
                return 0;
            case 18:
                this.f240002x = aVar3.g(iIntValue);
                arrayMap.put(18, Boolean.TRUE);
                return 0;
            case 19:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kj kjVar = new kj();
                    if (bArr != null && bArr.length > 0) {
                        kjVar.parseFrom(bArr);
                    }
                    this.f240003y.add(kjVar);
                }
                arrayMap.put(19, Boolean.TRUE);
                return 0;
            case 20:
                this.f240004z = aVar3.g(iIntValue);
                arrayMap.put(20, Boolean.TRUE);
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                arrayMap.put(21, Boolean.TRUE);
                return 0;
            case 22:
                this.B = aVar3.g(iIntValue);
                arrayMap.put(22, Boolean.TRUE);
                return 0;
            case 23:
                this.C = aVar3.g(iIntValue);
                arrayMap.put(23, Boolean.TRUE);
                return 0;
            case 24:
                this.D = aVar3.g(iIntValue);
                arrayMap.put(24, Boolean.TRUE);
                return 0;
            case 25:
                this.E = aVar3.k(iIntValue);
                arrayMap.put(25, Boolean.TRUE);
                return 0;
            case 26:
                this.F = aVar3.g(iIntValue);
                arrayMap.put(26, Boolean.TRUE);
                return 0;
            case 27:
                this.G = aVar3.f(iIntValue);
                arrayMap.put(27, Boolean.TRUE);
                return 0;
            case 28:
                this.H = aVar3.f(iIntValue);
                arrayMap.put(28, Boolean.TRUE);
                return 0;
            case 29:
                this.I = aVar3.f(iIntValue);
                arrayMap.put(29, Boolean.TRUE);
                return 0;
            case 30:
                this.f239984J = aVar3.f(iIntValue);
                arrayMap.put(30, Boolean.TRUE);
                return 0;
            case 31:
                this.K = aVar3.d(iIntValue);
                arrayMap.put(31, Boolean.TRUE);
                return 0;
            case 32:
                this.L = aVar3.k(iIntValue);
                arrayMap.put(32, Boolean.TRUE);
                return 0;
            case 33:
                this.M = aVar3.g(iIntValue);
                arrayMap.put(33, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }
}
