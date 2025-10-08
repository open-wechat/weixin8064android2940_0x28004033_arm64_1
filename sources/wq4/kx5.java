package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kx5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403556d;

    /* renamed from: e, reason: collision with root package name */
    public int f403557e;

    /* renamed from: f, reason: collision with root package name */
    public int f403558f;

    /* renamed from: g, reason: collision with root package name */
    public int f403559g;

    /* renamed from: h, reason: collision with root package name */
    public jy5 f403560h;

    /* renamed from: i, reason: collision with root package name */
    public int f403561i;

    /* renamed from: m, reason: collision with root package name */
    public int f403562m;

    /* renamed from: n, reason: collision with root package name */
    public int f403563n;

    /* renamed from: o, reason: collision with root package name */
    public int f403564o;

    /* renamed from: p, reason: collision with root package name */
    public int f403565p;

    /* renamed from: q, reason: collision with root package name */
    public int f403566q;

    /* renamed from: r, reason: collision with root package name */
    public int f403567r;

    /* renamed from: s, reason: collision with root package name */
    public int f403568s;

    /* renamed from: t, reason: collision with root package name */
    public e06 f403569t;

    /* renamed from: u, reason: collision with root package name */
    public int f403570u;

    /* renamed from: v, reason: collision with root package name */
    public int f403571v;

    /* renamed from: w, reason: collision with root package name */
    public int f403572w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kx5)) {
            return false;
        }
        kx5 kx5Var = (kx5) fVar;
        return oy0.f.a(Integer.valueOf(this.f403556d), Integer.valueOf(kx5Var.f403556d)) && oy0.f.a(Integer.valueOf(this.f403557e), Integer.valueOf(kx5Var.f403557e)) && oy0.f.a(Integer.valueOf(this.f403558f), Integer.valueOf(kx5Var.f403558f)) && oy0.f.a(Integer.valueOf(this.f403559g), Integer.valueOf(kx5Var.f403559g)) && oy0.f.a(this.f403560h, kx5Var.f403560h) && oy0.f.a(Integer.valueOf(this.f403561i), Integer.valueOf(kx5Var.f403561i)) && oy0.f.a(Integer.valueOf(this.f403562m), Integer.valueOf(kx5Var.f403562m)) && oy0.f.a(Integer.valueOf(this.f403563n), Integer.valueOf(kx5Var.f403563n)) && oy0.f.a(Integer.valueOf(this.f403564o), Integer.valueOf(kx5Var.f403564o)) && oy0.f.a(Integer.valueOf(this.f403565p), Integer.valueOf(kx5Var.f403565p)) && oy0.f.a(Integer.valueOf(this.f403566q), Integer.valueOf(kx5Var.f403566q)) && oy0.f.a(Integer.valueOf(this.f403567r), Integer.valueOf(kx5Var.f403567r)) && oy0.f.a(Integer.valueOf(this.f403568s), Integer.valueOf(kx5Var.f403568s)) && oy0.f.a(this.f403569t, kx5Var.f403569t) && oy0.f.a(Integer.valueOf(this.f403570u), Integer.valueOf(kx5Var.f403570u)) && oy0.f.a(Integer.valueOf(this.f403571v), Integer.valueOf(kx5Var.f403571v)) && oy0.f.a(Integer.valueOf(this.f403572w), Integer.valueOf(kx5Var.f403572w));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403556d);
            aVar.e(2, this.f403557e);
            aVar.e(4, this.f403558f);
            aVar.e(5, this.f403559g);
            jy5 jy5Var = this.f403560h;
            if (jy5Var != null) {
                aVar.i(6, jy5Var.computeSize());
                this.f403560h.writeFields(aVar);
            }
            aVar.e(8, this.f403561i);
            aVar.e(9, this.f403562m);
            aVar.e(10, this.f403563n);
            aVar.e(11, this.f403564o);
            aVar.e(13, this.f403565p);
            aVar.e(14, this.f403566q);
            aVar.e(15, this.f403567r);
            aVar.e(16, this.f403568s);
            e06 e06Var = this.f403569t;
            if (e06Var != null) {
                aVar.i(17, e06Var.computeSize());
                this.f403569t.writeFields(aVar);
            }
            aVar.e(18, this.f403570u);
            aVar.e(19, this.f403571v);
            aVar.e(20, this.f403572w);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403556d) + 0 + gl5.a.e(2, this.f403557e) + gl5.a.e(4, this.f403558f) + gl5.a.e(5, this.f403559g);
            jy5 jy5Var2 = this.f403560h;
            if (jy5Var2 != null) {
                iE += gl5.a.i(6, jy5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f403561i) + gl5.a.e(9, this.f403562m) + gl5.a.e(10, this.f403563n) + gl5.a.e(11, this.f403564o) + gl5.a.e(13, this.f403565p) + gl5.a.e(14, this.f403566q) + gl5.a.e(15, this.f403567r) + gl5.a.e(16, this.f403568s);
            e06 e06Var2 = this.f403569t;
            if (e06Var2 != null) {
                iE2 += gl5.a.i(17, e06Var2.computeSize());
            }
            return iE2 + gl5.a.e(18, this.f403570u) + gl5.a.e(19, this.f403571v) + gl5.a.e(20, this.f403572w);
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
        kx5 kx5Var = (kx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kx5Var.f403556d = aVar3.g(iIntValue);
                return 0;
            case 2:
                kx5Var.f403557e = aVar3.g(iIntValue);
                return 0;
            case 3:
            case 7:
            case 12:
            default:
                return -1;
            case 4:
                kx5Var.f403558f = aVar3.g(iIntValue);
                return 0;
            case 5:
                kx5Var.f403559g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jy5 jy5Var3 = new jy5();
                    if (bArr != null && bArr.length > 0) {
                        jy5Var3.parseFrom(bArr);
                    }
                    kx5Var.f403560h = jy5Var3;
                }
                return 0;
            case 8:
                kx5Var.f403561i = aVar3.g(iIntValue);
                return 0;
            case 9:
                kx5Var.f403562m = aVar3.g(iIntValue);
                return 0;
            case 10:
                kx5Var.f403563n = aVar3.g(iIntValue);
                return 0;
            case 11:
                kx5Var.f403564o = aVar3.g(iIntValue);
                return 0;
            case 13:
                kx5Var.f403565p = aVar3.g(iIntValue);
                return 0;
            case 14:
                kx5Var.f403566q = aVar3.g(iIntValue);
                return 0;
            case 15:
                kx5Var.f403567r = aVar3.g(iIntValue);
                return 0;
            case 16:
                kx5Var.f403568s = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    e06 e06Var3 = new e06();
                    if (bArr2 != null && bArr2.length > 0) {
                        e06Var3.parseFrom(bArr2);
                    }
                    kx5Var.f403569t = e06Var3;
                }
                return 0;
            case 18:
                kx5Var.f403570u = aVar3.g(iIntValue);
                return 0;
            case 19:
                kx5Var.f403571v = aVar3.g(iIntValue);
                return 0;
            case 20:
                kx5Var.f403572w = aVar3.g(iIntValue);
                return 0;
        }
    }
}
