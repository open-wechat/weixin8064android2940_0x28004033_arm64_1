package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class d60 extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public i60 K;

    /* renamed from: d, reason: collision with root package name */
    public int f239215d;

    /* renamed from: e, reason: collision with root package name */
    public int f239216e;

    /* renamed from: f, reason: collision with root package name */
    public int f239217f;

    /* renamed from: g, reason: collision with root package name */
    public int f239218g;

    /* renamed from: h, reason: collision with root package name */
    public int f239219h;

    /* renamed from: i, reason: collision with root package name */
    public int f239220i;

    /* renamed from: m, reason: collision with root package name */
    public int f239221m;

    /* renamed from: n, reason: collision with root package name */
    public int f239222n;

    /* renamed from: o, reason: collision with root package name */
    public int f239223o;

    /* renamed from: p, reason: collision with root package name */
    public int f239224p;

    /* renamed from: q, reason: collision with root package name */
    public int f239225q;

    /* renamed from: r, reason: collision with root package name */
    public int f239226r;

    /* renamed from: s, reason: collision with root package name */
    public int f239227s;

    /* renamed from: t, reason: collision with root package name */
    public int f239228t;

    /* renamed from: u, reason: collision with root package name */
    public int f239229u;

    /* renamed from: v, reason: collision with root package name */
    public int f239230v;

    /* renamed from: w, reason: collision with root package name */
    public int f239231w;

    /* renamed from: x, reason: collision with root package name */
    public int f239232x;

    /* renamed from: y, reason: collision with root package name */
    public int f239233y;

    /* renamed from: z, reason: collision with root package name */
    public int f239234z;

    /* renamed from: J, reason: collision with root package name */
    public final LinkedList f239214J = new LinkedList();
    public final boolean[] L = new boolean[32];

    static {
        new d60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d60 parseFrom(byte[] bArr) {
        return (d60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d60)) {
            return false;
        }
        d60 d60Var = (d60) fVar;
        return oy0.f.a(Integer.valueOf(this.f239215d), Integer.valueOf(d60Var.f239215d)) && oy0.f.a(Integer.valueOf(this.f239216e), Integer.valueOf(d60Var.f239216e)) && oy0.f.a(Integer.valueOf(this.f239217f), Integer.valueOf(d60Var.f239217f)) && oy0.f.a(Integer.valueOf(this.f239218g), Integer.valueOf(d60Var.f239218g)) && oy0.f.a(Integer.valueOf(this.f239219h), Integer.valueOf(d60Var.f239219h)) && oy0.f.a(Integer.valueOf(this.f239220i), Integer.valueOf(d60Var.f239220i)) && oy0.f.a(Integer.valueOf(this.f239221m), Integer.valueOf(d60Var.f239221m)) && oy0.f.a(Integer.valueOf(this.f239222n), Integer.valueOf(d60Var.f239222n)) && oy0.f.a(Integer.valueOf(this.f239223o), Integer.valueOf(d60Var.f239223o)) && oy0.f.a(Integer.valueOf(this.f239224p), Integer.valueOf(d60Var.f239224p)) && oy0.f.a(Integer.valueOf(this.f239225q), Integer.valueOf(d60Var.f239225q)) && oy0.f.a(Integer.valueOf(this.f239226r), Integer.valueOf(d60Var.f239226r)) && oy0.f.a(Integer.valueOf(this.f239227s), Integer.valueOf(d60Var.f239227s)) && oy0.f.a(Integer.valueOf(this.f239228t), Integer.valueOf(d60Var.f239228t)) && oy0.f.a(Integer.valueOf(this.f239229u), Integer.valueOf(d60Var.f239229u)) && oy0.f.a(Integer.valueOf(this.f239230v), Integer.valueOf(d60Var.f239230v)) && oy0.f.a(Integer.valueOf(this.f239231w), Integer.valueOf(d60Var.f239231w)) && oy0.f.a(Integer.valueOf(this.f239232x), Integer.valueOf(d60Var.f239232x)) && oy0.f.a(Integer.valueOf(this.f239233y), Integer.valueOf(d60Var.f239233y)) && oy0.f.a(Integer.valueOf(this.f239234z), Integer.valueOf(d60Var.f239234z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(d60Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(d60Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(d60Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(d60Var.D)) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(d60Var.E)) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(d60Var.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(d60Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(d60Var.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(d60Var.I)) && oy0.f.a(this.f239214J, d60Var.f239214J) && oy0.f.a(this.K, d60Var.K);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.L;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239215d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239216e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239217f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239218g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239219h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239220i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239221m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f239222n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f239223o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f239224p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f239225q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f239226r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f239227s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f239228t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f239229u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f239230v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f239231w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f239232x);
            }
            if (zArr[19]) {
                aVar.e(19, this.f239233y);
            }
            if (zArr[20]) {
                aVar.e(20, this.f239234z);
            }
            if (zArr[21]) {
                aVar.e(21, this.A);
            }
            if (zArr[22]) {
                aVar.e(22, this.B);
            }
            if (zArr[23]) {
                aVar.e(23, this.C);
            }
            if (zArr[24]) {
                aVar.e(24, this.D);
            }
            if (zArr[25]) {
                aVar.e(25, this.E);
            }
            if (zArr[26]) {
                aVar.e(26, this.F);
            }
            if (zArr[27]) {
                aVar.e(27, this.G);
            }
            if (zArr[28]) {
                aVar.e(28, this.H);
            }
            if (zArr[29]) {
                aVar.e(29, this.I);
            }
            aVar.g(30, 2, this.f239214J);
            i60 i60Var = this.K;
            if (i60Var != null && zArr[31]) {
                aVar.i(31, i60Var.computeSize());
                this.K.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f239215d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239216e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239217f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239218g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f239219h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239220i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f239221m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f239222n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f239223o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f239224p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f239225q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f239226r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f239227s);
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f239228t);
            }
            if (zArr[15]) {
                iE += gl5.a.e(15, this.f239229u);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f239230v);
            }
            if (zArr[17]) {
                iE += gl5.a.e(17, this.f239231w);
            }
            if (zArr[18]) {
                iE += gl5.a.e(18, this.f239232x);
            }
            if (zArr[19]) {
                iE += gl5.a.e(19, this.f239233y);
            }
            if (zArr[20]) {
                iE += gl5.a.e(20, this.f239234z);
            }
            if (zArr[21]) {
                iE += gl5.a.e(21, this.A);
            }
            if (zArr[22]) {
                iE += gl5.a.e(22, this.B);
            }
            if (zArr[23]) {
                iE += gl5.a.e(23, this.C);
            }
            if (zArr[24]) {
                iE += gl5.a.e(24, this.D);
            }
            if (zArr[25]) {
                iE += gl5.a.e(25, this.E);
            }
            if (zArr[26]) {
                iE += gl5.a.e(26, this.F);
            }
            if (zArr[27]) {
                iE += gl5.a.e(27, this.G);
            }
            if (zArr[28]) {
                iE += gl5.a.e(28, this.H);
            }
            if (zArr[29]) {
                iE += gl5.a.e(29, this.I);
            }
            int iG = iE + gl5.a.g(30, 2, this.f239214J);
            i60 i60Var2 = this.K;
            return (i60Var2 == null || !zArr[31]) ? iG : iG + gl5.a.i(31, i60Var2.computeSize());
        }
        if (i16 == 2) {
            this.f239214J.clear();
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
                this.f239215d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239216e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239217f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239218g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239219h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239220i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239221m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239222n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239223o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239224p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239225q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239226r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239227s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f239228t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f239229u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f239230v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f239231w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f239232x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f239233y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f239234z = aVar3.g(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.g(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.g(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.g(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.g(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.g(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.g(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.g(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.g(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f239214J.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    i60 i60Var3 = new i60();
                    if (bArr != null && bArr.length > 0) {
                        i60Var3.parseFrom(bArr);
                    }
                    this.K = i60Var3;
                }
                zArr[31] = true;
                return 0;
            default:
                return -1;
        }
    }
}
