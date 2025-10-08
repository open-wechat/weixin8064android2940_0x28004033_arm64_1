package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class cc0 extends com.tencent.mm.protobuf.f {
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public final boolean[] E = new boolean[26];

    /* renamed from: d */
    public float f238921d;

    /* renamed from: e */
    public int f238922e;

    /* renamed from: f */
    public int f238923f;

    /* renamed from: g */
    public eb0 f238924g;

    /* renamed from: h */
    public boolean f238925h;

    /* renamed from: i */
    public boolean f238926i;

    /* renamed from: m */
    public int f238927m;

    /* renamed from: n */
    public String f238928n;

    /* renamed from: o */
    public int f238929o;

    /* renamed from: p */
    public int f238930p;

    /* renamed from: q */
    public long f238931q;

    /* renamed from: r */
    public long f238932r;

    /* renamed from: s */
    public long f238933s;

    /* renamed from: t */
    public boolean f238934t;

    /* renamed from: u */
    public int f238935u;

    /* renamed from: v */
    public com.tencent.mm.protobuf.g f238936v;

    /* renamed from: w */
    public String f238937w;

    /* renamed from: x */
    public boolean f238938x;

    /* renamed from: y */
    public boolean f238939y;

    /* renamed from: z */
    public boolean f238940z;

    static {
        new cc0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public cc0 parseFrom(byte[] bArr) {
        return (cc0) super.parseFrom(bArr);
    }

    public cc0 c(float f16) {
        this.f238921d = f16;
        this.E[1] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cc0)) {
            return false;
        }
        cc0 cc0Var = (cc0) fVar;
        return oy0.f.a(Float.valueOf(this.f238921d), Float.valueOf(cc0Var.f238921d)) && oy0.f.a(Integer.valueOf(this.f238922e), Integer.valueOf(cc0Var.f238922e)) && oy0.f.a(Integer.valueOf(this.f238923f), Integer.valueOf(cc0Var.f238923f)) && oy0.f.a(this.f238924g, cc0Var.f238924g) && oy0.f.a(Boolean.valueOf(this.f238925h), Boolean.valueOf(cc0Var.f238925h)) && oy0.f.a(Boolean.valueOf(this.f238926i), Boolean.valueOf(cc0Var.f238926i)) && oy0.f.a(Integer.valueOf(this.f238927m), Integer.valueOf(cc0Var.f238927m)) && oy0.f.a(this.f238928n, cc0Var.f238928n) && oy0.f.a(Integer.valueOf(this.f238929o), Integer.valueOf(cc0Var.f238929o)) && oy0.f.a(Integer.valueOf(this.f238930p), Integer.valueOf(cc0Var.f238930p)) && oy0.f.a(Long.valueOf(this.f238931q), Long.valueOf(cc0Var.f238931q)) && oy0.f.a(Long.valueOf(this.f238932r), Long.valueOf(cc0Var.f238932r)) && oy0.f.a(Long.valueOf(this.f238933s), Long.valueOf(cc0Var.f238933s)) && oy0.f.a(Boolean.valueOf(this.f238934t), Boolean.valueOf(cc0Var.f238934t)) && oy0.f.a(Integer.valueOf(this.f238935u), Integer.valueOf(cc0Var.f238935u)) && oy0.f.a(this.f238936v, cc0Var.f238936v) && oy0.f.a(this.f238937w, cc0Var.f238937w) && oy0.f.a(Boolean.valueOf(this.f238938x), Boolean.valueOf(cc0Var.f238938x)) && oy0.f.a(Boolean.valueOf(this.f238939y), Boolean.valueOf(cc0Var.f238939y)) && oy0.f.a(Boolean.valueOf(this.f238940z), Boolean.valueOf(cc0Var.f238940z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(cc0Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(cc0Var.B)) && oy0.f.a(Boolean.valueOf(this.C), Boolean.valueOf(cc0Var.C)) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(cc0Var.D));
    }

    public cc0 d(int i16) {
        this.f238922e = i16;
        this.E[2] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.E;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f238921d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238922e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238923f);
            }
            eb0 eb0Var = this.f238924g;
            if (eb0Var != null && zArr[4]) {
                aVar.i(4, eb0Var.computeSize());
                this.f238924g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.a(5, this.f238925h);
            }
            if (zArr[7]) {
                aVar.a(7, this.f238926i);
            }
            if (zArr[8]) {
                aVar.e(8, this.f238927m);
            }
            String str = this.f238928n;
            if (str != null && zArr[9]) {
                aVar.j(9, str);
            }
            if (zArr[10]) {
                aVar.e(10, this.f238929o);
            }
            if (zArr[11]) {
                aVar.e(11, this.f238930p);
            }
            if (zArr[12]) {
                aVar.h(12, this.f238931q);
            }
            if (zArr[13]) {
                aVar.h(13, this.f238932r);
            }
            if (zArr[14]) {
                aVar.h(14, this.f238933s);
            }
            if (zArr[15]) {
                aVar.a(15, this.f238934t);
            }
            if (zArr[16]) {
                aVar.e(16, this.f238935u);
            }
            com.tencent.mm.protobuf.g gVar = this.f238936v;
            if (gVar != null && zArr[17]) {
                aVar.b(17, gVar);
            }
            String str2 = this.f238937w;
            if (str2 != null && zArr[18]) {
                aVar.j(18, str2);
            }
            if (zArr[19]) {
                aVar.a(19, this.f238938x);
            }
            if (zArr[20]) {
                aVar.a(20, this.f238939y);
            }
            if (zArr[21]) {
                aVar.a(21, this.f238940z);
            }
            if (zArr[22]) {
                aVar.e(22, this.A);
            }
            if (zArr[23]) {
                aVar.e(23, this.B);
            }
            if (zArr[24]) {
                aVar.a(24, this.C);
            }
            if (zArr[25]) {
                aVar.a(25, this.D);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? gl5.a.d(1, this.f238921d) + 0 : 0;
            if (zArr[2]) {
                iD += gl5.a.e(2, this.f238922e);
            }
            if (zArr[3]) {
                iD += gl5.a.e(3, this.f238923f);
            }
            eb0 eb0Var2 = this.f238924g;
            if (eb0Var2 != null && zArr[4]) {
                iD += gl5.a.i(4, eb0Var2.computeSize());
            }
            if (zArr[5]) {
                iD += gl5.a.a(5, this.f238925h);
            }
            if (zArr[7]) {
                iD += gl5.a.a(7, this.f238926i);
            }
            if (zArr[8]) {
                iD += gl5.a.e(8, this.f238927m);
            }
            String str3 = this.f238928n;
            if (str3 != null && zArr[9]) {
                iD += gl5.a.j(9, str3);
            }
            if (zArr[10]) {
                iD += gl5.a.e(10, this.f238929o);
            }
            if (zArr[11]) {
                iD += gl5.a.e(11, this.f238930p);
            }
            if (zArr[12]) {
                iD += gl5.a.h(12, this.f238931q);
            }
            if (zArr[13]) {
                iD += gl5.a.h(13, this.f238932r);
            }
            if (zArr[14]) {
                iD += gl5.a.h(14, this.f238933s);
            }
            if (zArr[15]) {
                iD += gl5.a.a(15, this.f238934t);
            }
            if (zArr[16]) {
                iD += gl5.a.e(16, this.f238935u);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238936v;
            if (gVar2 != null && zArr[17]) {
                iD += gl5.a.b(17, gVar2);
            }
            String str4 = this.f238937w;
            if (str4 != null && zArr[18]) {
                iD += gl5.a.j(18, str4);
            }
            if (zArr[19]) {
                iD += gl5.a.a(19, this.f238938x);
            }
            if (zArr[20]) {
                iD += gl5.a.a(20, this.f238939y);
            }
            if (zArr[21]) {
                iD += gl5.a.a(21, this.f238940z);
            }
            if (zArr[22]) {
                iD += gl5.a.e(22, this.A);
            }
            if (zArr[23]) {
                iD += gl5.a.e(23, this.B);
            }
            if (zArr[24]) {
                iD += gl5.a.a(24, this.C);
            }
            return zArr[25] ? iD + gl5.a.a(25, this.D) : iD;
        }
        if (i16 == 2) {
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
                this.f238921d = aVar3.f(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238922e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238923f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    eb0 eb0Var3 = new eb0();
                    if (bArr != null && bArr.length > 0) {
                        eb0Var3.parseFrom(bArr);
                    }
                    this.f238924g = eb0Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f238925h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                this.f238926i = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238927m = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238928n = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238929o = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238930p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238931q = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238932r = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238933s = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f238934t = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f238935u = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f238936v = aVar3.d(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f238937w = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f238938x = aVar3.c(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f238939y = aVar3.c(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.f238940z = aVar3.c(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.A = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.B = aVar3.g(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.C = aVar3.c(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                this.D = aVar3.c(iIntValue);
                zArr[25] = true;
                return 0;
        }
    }
}
