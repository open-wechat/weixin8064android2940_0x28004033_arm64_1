package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v9 extends com.tencent.mm.protobuf.f {
    public String A;
    public long B;
    public int C;
    public a4 D;
    public int E;
    public String F;
    public long G;
    public int H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f245316J;
    public int K;
    public int L;

    /* renamed from: d, reason: collision with root package name */
    public long f245317d;

    /* renamed from: e, reason: collision with root package name */
    public int f245318e;

    /* renamed from: f, reason: collision with root package name */
    public int f245319f;

    /* renamed from: g, reason: collision with root package name */
    public int f245320g;

    /* renamed from: h, reason: collision with root package name */
    public int f245321h;

    /* renamed from: i, reason: collision with root package name */
    public int f245322i;

    /* renamed from: m, reason: collision with root package name */
    public int f245323m;

    /* renamed from: n, reason: collision with root package name */
    public int f245324n;

    /* renamed from: o, reason: collision with root package name */
    public int f245325o;

    /* renamed from: p, reason: collision with root package name */
    public int f245326p;

    /* renamed from: r, reason: collision with root package name */
    public int f245328r;

    /* renamed from: s, reason: collision with root package name */
    public int f245329s;

    /* renamed from: t, reason: collision with root package name */
    public int f245330t;

    /* renamed from: u, reason: collision with root package name */
    public String f245331u;

    /* renamed from: v, reason: collision with root package name */
    public long f245332v;

    /* renamed from: w, reason: collision with root package name */
    public int f245333w;

    /* renamed from: x, reason: collision with root package name */
    public int f245334x;

    /* renamed from: y, reason: collision with root package name */
    public String f245335y;

    /* renamed from: z, reason: collision with root package name */
    public int f245336z;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f245327q = new LinkedList();
    public final boolean[] M = new boolean[33];

    static {
        new v9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v9 parseFrom(byte[] bArr) {
        return (v9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v9)) {
            return false;
        }
        v9 v9Var = (v9) fVar;
        return oy0.f.a(Long.valueOf(this.f245317d), Long.valueOf(v9Var.f245317d)) && oy0.f.a(Integer.valueOf(this.f245318e), Integer.valueOf(v9Var.f245318e)) && oy0.f.a(Integer.valueOf(this.f245319f), Integer.valueOf(v9Var.f245319f)) && oy0.f.a(Integer.valueOf(this.f245320g), Integer.valueOf(v9Var.f245320g)) && oy0.f.a(Integer.valueOf(this.f245321h), Integer.valueOf(v9Var.f245321h)) && oy0.f.a(Integer.valueOf(this.f245322i), Integer.valueOf(v9Var.f245322i)) && oy0.f.a(Integer.valueOf(this.f245323m), Integer.valueOf(v9Var.f245323m)) && oy0.f.a(Integer.valueOf(this.f245324n), Integer.valueOf(v9Var.f245324n)) && oy0.f.a(Integer.valueOf(this.f245325o), Integer.valueOf(v9Var.f245325o)) && oy0.f.a(Integer.valueOf(this.f245326p), Integer.valueOf(v9Var.f245326p)) && oy0.f.a(this.f245327q, v9Var.f245327q) && oy0.f.a(Integer.valueOf(this.f245328r), Integer.valueOf(v9Var.f245328r)) && oy0.f.a(Integer.valueOf(this.f245329s), Integer.valueOf(v9Var.f245329s)) && oy0.f.a(Integer.valueOf(this.f245330t), Integer.valueOf(v9Var.f245330t)) && oy0.f.a(this.f245331u, v9Var.f245331u) && oy0.f.a(Long.valueOf(this.f245332v), Long.valueOf(v9Var.f245332v)) && oy0.f.a(Integer.valueOf(this.f245333w), Integer.valueOf(v9Var.f245333w)) && oy0.f.a(Integer.valueOf(this.f245334x), Integer.valueOf(v9Var.f245334x)) && oy0.f.a(this.f245335y, v9Var.f245335y) && oy0.f.a(Integer.valueOf(this.f245336z), Integer.valueOf(v9Var.f245336z)) && oy0.f.a(this.A, v9Var.A) && oy0.f.a(Long.valueOf(this.B), Long.valueOf(v9Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(v9Var.C)) && oy0.f.a(this.D, v9Var.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(v9Var.E)) && oy0.f.a(this.F, v9Var.F) && oy0.f.a(Long.valueOf(this.G), Long.valueOf(v9Var.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(v9Var.H)) && oy0.f.a(Long.valueOf(this.I), Long.valueOf(v9Var.I)) && oy0.f.a(Long.valueOf(this.f245316J), Long.valueOf(v9Var.f245316J)) && oy0.f.a(Integer.valueOf(this.K), Integer.valueOf(v9Var.K)) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(v9Var.L));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.M;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245317d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245318e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245319f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245320g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f245321h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f245322i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245323m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f245324n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f245325o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f245326p);
            }
            aVar.g(11, 8, this.f245327q);
            if (zArr[12]) {
                aVar.e(12, this.f245328r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f245329s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f245330t);
            }
            String str = this.f245331u;
            if (str != null && zArr[15]) {
                aVar.j(15, str);
            }
            if (zArr[16]) {
                aVar.h(16, this.f245332v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f245333w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f245334x);
            }
            String str2 = this.f245335y;
            if (str2 != null && zArr[19]) {
                aVar.j(19, str2);
            }
            if (zArr[20]) {
                aVar.e(20, this.f245336z);
            }
            String str3 = this.A;
            if (str3 != null && zArr[21]) {
                aVar.j(21, str3);
            }
            if (zArr[22]) {
                aVar.h(22, this.B);
            }
            if (zArr[23]) {
                aVar.e(23, this.C);
            }
            a4 a4Var = this.D;
            if (a4Var != null && zArr[24]) {
                aVar.i(24, a4Var.computeSize());
                this.D.writeFields(aVar);
            }
            if (zArr[25]) {
                aVar.e(25, this.E);
            }
            String str4 = this.F;
            if (str4 != null && zArr[26]) {
                aVar.j(26, str4);
            }
            if (zArr[27]) {
                aVar.h(27, this.G);
            }
            if (zArr[28]) {
                aVar.e(28, this.H);
            }
            if (zArr[29]) {
                aVar.h(29, this.I);
            }
            if (zArr[30]) {
                aVar.h(30, this.f245316J);
            }
            if (zArr[31]) {
                aVar.e(31, this.K);
            }
            if (zArr[32]) {
                aVar.e(32, this.L);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f245317d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f245318e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f245319f);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f245320g);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f245321h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f245322i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f245323m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f245324n);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f245325o);
            }
            if (zArr[10]) {
                iH += gl5.a.e(10, this.f245326p);
            }
            int iG = iH + gl5.a.g(11, 8, this.f245327q);
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f245328r);
            }
            if (zArr[13]) {
                iG += gl5.a.e(13, this.f245329s);
            }
            if (zArr[14]) {
                iG += gl5.a.e(14, this.f245330t);
            }
            String str5 = this.f245331u;
            if (str5 != null && zArr[15]) {
                iG += gl5.a.j(15, str5);
            }
            if (zArr[16]) {
                iG += gl5.a.h(16, this.f245332v);
            }
            if (zArr[17]) {
                iG += gl5.a.e(17, this.f245333w);
            }
            if (zArr[18]) {
                iG += gl5.a.e(18, this.f245334x);
            }
            String str6 = this.f245335y;
            if (str6 != null && zArr[19]) {
                iG += gl5.a.j(19, str6);
            }
            if (zArr[20]) {
                iG += gl5.a.e(20, this.f245336z);
            }
            String str7 = this.A;
            if (str7 != null && zArr[21]) {
                iG += gl5.a.j(21, str7);
            }
            if (zArr[22]) {
                iG += gl5.a.h(22, this.B);
            }
            if (zArr[23]) {
                iG += gl5.a.e(23, this.C);
            }
            a4 a4Var2 = this.D;
            if (a4Var2 != null && zArr[24]) {
                iG += gl5.a.i(24, a4Var2.computeSize());
            }
            if (zArr[25]) {
                iG += gl5.a.e(25, this.E);
            }
            String str8 = this.F;
            if (str8 != null && zArr[26]) {
                iG += gl5.a.j(26, str8);
            }
            if (zArr[27]) {
                iG += gl5.a.h(27, this.G);
            }
            if (zArr[28]) {
                iG += gl5.a.e(28, this.H);
            }
            if (zArr[29]) {
                iG += gl5.a.h(29, this.I);
            }
            if (zArr[30]) {
                iG += gl5.a.h(30, this.f245316J);
            }
            if (zArr[31]) {
                iG += gl5.a.e(31, this.K);
            }
            return zArr[32] ? iG + gl5.a.e(32, this.L) : iG;
        }
        if (i16 == 2) {
            this.f245327q.clear();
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
                this.f245317d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245318e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245319f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245320g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245321h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245322i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245323m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245324n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f245325o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f245326p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    bt btVar = new bt();
                    if (bArr != null && bArr.length > 0) {
                        btVar.parseFrom(bArr);
                    }
                    this.f245327q.add(btVar);
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f245328r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f245329s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f245330t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f245331u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f245332v = aVar3.i(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f245333w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f245334x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f245335y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f245336z = aVar3.g(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.i(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.g(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a4 a4Var3 = new a4();
                    if (bArr2 != null && bArr2.length > 0) {
                        a4Var3.parseFrom(bArr2);
                    }
                    this.D = a4Var3;
                }
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.g(iIntValue);
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.k(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.i(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.g(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.i(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f245316J = aVar3.i(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.g(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L = aVar3.g(iIntValue);
                zArr[32] = true;
                return 0;
            default:
                return -1;
        }
    }
}
