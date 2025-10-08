package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h30 extends com.tencent.mm.protobuf.f {
    public String A;
    public int B;
    public int C;
    public int D;
    public String E;
    public final boolean[] F = new boolean[26];

    /* renamed from: d, reason: collision with root package name */
    public long f240529d;

    /* renamed from: e, reason: collision with root package name */
    public int f240530e;

    /* renamed from: f, reason: collision with root package name */
    public j30 f240531f;

    /* renamed from: g, reason: collision with root package name */
    public int f240532g;

    /* renamed from: h, reason: collision with root package name */
    public int f240533h;

    /* renamed from: i, reason: collision with root package name */
    public int f240534i;

    /* renamed from: m, reason: collision with root package name */
    public int f240535m;

    /* renamed from: n, reason: collision with root package name */
    public int f240536n;

    /* renamed from: o, reason: collision with root package name */
    public int f240537o;

    /* renamed from: p, reason: collision with root package name */
    public String f240538p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f240539q;

    /* renamed from: r, reason: collision with root package name */
    public int f240540r;

    /* renamed from: s, reason: collision with root package name */
    public String f240541s;

    /* renamed from: t, reason: collision with root package name */
    public int f240542t;

    /* renamed from: u, reason: collision with root package name */
    public int f240543u;

    /* renamed from: v, reason: collision with root package name */
    public int f240544v;

    /* renamed from: w, reason: collision with root package name */
    public String f240545w;

    /* renamed from: x, reason: collision with root package name */
    public int f240546x;

    /* renamed from: y, reason: collision with root package name */
    public n30 f240547y;

    /* renamed from: z, reason: collision with root package name */
    public int f240548z;

    static {
        new h30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h30 parseFrom(byte[] bArr) {
        return (h30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h30)) {
            return false;
        }
        h30 h30Var = (h30) fVar;
        return oy0.f.a(Long.valueOf(this.f240529d), Long.valueOf(h30Var.f240529d)) && oy0.f.a(Integer.valueOf(this.f240530e), Integer.valueOf(h30Var.f240530e)) && oy0.f.a(this.f240531f, h30Var.f240531f) && oy0.f.a(Integer.valueOf(this.f240532g), Integer.valueOf(h30Var.f240532g)) && oy0.f.a(Integer.valueOf(this.f240533h), Integer.valueOf(h30Var.f240533h)) && oy0.f.a(Integer.valueOf(this.f240534i), Integer.valueOf(h30Var.f240534i)) && oy0.f.a(Integer.valueOf(this.f240535m), Integer.valueOf(h30Var.f240535m)) && oy0.f.a(Integer.valueOf(this.f240536n), Integer.valueOf(h30Var.f240536n)) && oy0.f.a(Integer.valueOf(this.f240537o), Integer.valueOf(h30Var.f240537o)) && oy0.f.a(this.f240538p, h30Var.f240538p) && oy0.f.a(Boolean.valueOf(this.f240539q), Boolean.valueOf(h30Var.f240539q)) && oy0.f.a(Integer.valueOf(this.f240540r), Integer.valueOf(h30Var.f240540r)) && oy0.f.a(this.f240541s, h30Var.f240541s) && oy0.f.a(Integer.valueOf(this.f240542t), Integer.valueOf(h30Var.f240542t)) && oy0.f.a(Integer.valueOf(this.f240543u), Integer.valueOf(h30Var.f240543u)) && oy0.f.a(Integer.valueOf(this.f240544v), Integer.valueOf(h30Var.f240544v)) && oy0.f.a(this.f240545w, h30Var.f240545w) && oy0.f.a(Integer.valueOf(this.f240546x), Integer.valueOf(h30Var.f240546x)) && oy0.f.a(this.f240547y, h30Var.f240547y) && oy0.f.a(Integer.valueOf(this.f240548z), Integer.valueOf(h30Var.f240548z)) && oy0.f.a(this.A, h30Var.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(h30Var.B)) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(h30Var.C)) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(h30Var.D)) && oy0.f.a(this.E, h30Var.E);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.F;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240529d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240530e);
            }
            j30 j30Var = this.f240531f;
            if (j30Var != null && zArr[3]) {
                aVar.i(3, j30Var.computeSize());
                this.f240531f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240532g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240533h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240534i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240535m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f240536n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f240537o);
            }
            String str = this.f240538p;
            if (str != null && zArr[10]) {
                aVar.j(10, str);
            }
            if (zArr[11]) {
                aVar.a(11, this.f240539q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f240540r);
            }
            String str2 = this.f240541s;
            if (str2 != null && zArr[13]) {
                aVar.j(13, str2);
            }
            if (zArr[14]) {
                aVar.e(14, this.f240542t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f240543u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f240544v);
            }
            String str3 = this.f240545w;
            if (str3 != null && zArr[17]) {
                aVar.j(17, str3);
            }
            if (zArr[18]) {
                aVar.e(18, this.f240546x);
            }
            n30 n30Var = this.f240547y;
            if (n30Var != null && zArr[19]) {
                aVar.i(19, n30Var.computeSize());
                this.f240547y.writeFields(aVar);
            }
            if (zArr[20]) {
                aVar.e(20, this.f240548z);
            }
            String str4 = this.A;
            if (str4 != null && zArr[21]) {
                aVar.j(21, str4);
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
            String str5 = this.E;
            if (str5 != null && zArr[25]) {
                aVar.j(25, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f240529d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f240530e);
            }
            j30 j30Var2 = this.f240531f;
            if (j30Var2 != null && zArr[3]) {
                iH += gl5.a.i(3, j30Var2.computeSize());
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f240532g);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f240533h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f240534i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f240535m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f240536n);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f240537o);
            }
            String str6 = this.f240538p;
            if (str6 != null && zArr[10]) {
                iH += gl5.a.j(10, str6);
            }
            if (zArr[11]) {
                iH += gl5.a.a(11, this.f240539q);
            }
            if (zArr[12]) {
                iH += gl5.a.e(12, this.f240540r);
            }
            String str7 = this.f240541s;
            if (str7 != null && zArr[13]) {
                iH += gl5.a.j(13, str7);
            }
            if (zArr[14]) {
                iH += gl5.a.e(14, this.f240542t);
            }
            if (zArr[15]) {
                iH += gl5.a.e(15, this.f240543u);
            }
            if (zArr[16]) {
                iH += gl5.a.e(16, this.f240544v);
            }
            String str8 = this.f240545w;
            if (str8 != null && zArr[17]) {
                iH += gl5.a.j(17, str8);
            }
            if (zArr[18]) {
                iH += gl5.a.e(18, this.f240546x);
            }
            n30 n30Var2 = this.f240547y;
            if (n30Var2 != null && zArr[19]) {
                iH += gl5.a.i(19, n30Var2.computeSize());
            }
            if (zArr[20]) {
                iH += gl5.a.e(20, this.f240548z);
            }
            String str9 = this.A;
            if (str9 != null && zArr[21]) {
                iH += gl5.a.j(21, str9);
            }
            if (zArr[22]) {
                iH += gl5.a.e(22, this.B);
            }
            if (zArr[23]) {
                iH += gl5.a.e(23, this.C);
            }
            if (zArr[24]) {
                iH += gl5.a.e(24, this.D);
            }
            String str10 = this.E;
            return (str10 == null || !zArr[25]) ? iH : iH + gl5.a.j(25, str10);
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
                this.f240529d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240530e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    j30 j30Var3 = new j30();
                    if (bArr != null && bArr.length > 0) {
                        j30Var3.parseFrom(bArr);
                    }
                    this.f240531f = j30Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f240532g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240533h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240534i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240535m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240536n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240537o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240538p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240539q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240540r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240541s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f240542t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f240543u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f240544v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f240545w = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f240546x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    n30 n30Var3 = new n30();
                    if (bArr2 != null && bArr2.length > 0) {
                        n30Var3.parseFrom(bArr2);
                    }
                    this.f240547y = n30Var3;
                }
                zArr[19] = true;
                return 0;
            case 20:
                this.f240548z = aVar3.g(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.k(iIntValue);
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
                this.E = aVar3.k(iIntValue);
                zArr[25] = true;
                return 0;
            default:
                return -1;
        }
    }
}
