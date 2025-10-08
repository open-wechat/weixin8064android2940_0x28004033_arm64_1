package gf5;

/* loaded from: classes2.dex */
public class dd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239307d;

    /* renamed from: e, reason: collision with root package name */
    public int f239308e;

    /* renamed from: f, reason: collision with root package name */
    public long f239309f;

    /* renamed from: g, reason: collision with root package name */
    public long f239310g;

    /* renamed from: h, reason: collision with root package name */
    public long f239311h;

    /* renamed from: i, reason: collision with root package name */
    public long f239312i;

    /* renamed from: m, reason: collision with root package name */
    public long f239313m;

    /* renamed from: n, reason: collision with root package name */
    public long f239314n;

    /* renamed from: o, reason: collision with root package name */
    public long f239315o;

    /* renamed from: p, reason: collision with root package name */
    public long f239316p;

    /* renamed from: q, reason: collision with root package name */
    public int f239317q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f239318r = new boolean[12];

    static {
        new dd0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dd0 parseFrom(byte[] bArr) {
        return (dd0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dd0)) {
            return false;
        }
        dd0 dd0Var = (dd0) fVar;
        return oy0.f.a(Integer.valueOf(this.f239307d), Integer.valueOf(dd0Var.f239307d)) && oy0.f.a(Integer.valueOf(this.f239308e), Integer.valueOf(dd0Var.f239308e)) && oy0.f.a(Long.valueOf(this.f239309f), Long.valueOf(dd0Var.f239309f)) && oy0.f.a(Long.valueOf(this.f239310g), Long.valueOf(dd0Var.f239310g)) && oy0.f.a(Long.valueOf(this.f239311h), Long.valueOf(dd0Var.f239311h)) && oy0.f.a(Long.valueOf(this.f239312i), Long.valueOf(dd0Var.f239312i)) && oy0.f.a(Long.valueOf(this.f239313m), Long.valueOf(dd0Var.f239313m)) && oy0.f.a(Long.valueOf(this.f239314n), Long.valueOf(dd0Var.f239314n)) && oy0.f.a(Long.valueOf(this.f239315o), Long.valueOf(dd0Var.f239315o)) && oy0.f.a(Long.valueOf(this.f239316p), Long.valueOf(dd0Var.f239316p)) && oy0.f.a(Integer.valueOf(this.f239317q), Integer.valueOf(dd0Var.f239317q));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dd0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239318r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239307d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239308e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f239309f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f239310g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f239311h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f239312i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f239313m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f239314n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f239315o);
            }
            if (zArr[10]) {
                aVar.h(10, this.f239316p);
            }
            if (!zArr[11]) {
                return 0;
            }
            aVar.e(11, this.f239317q);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239307d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239308e);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f239309f);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f239310g);
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f239311h);
            }
            if (zArr[6]) {
                iE += gl5.a.h(6, this.f239312i);
            }
            if (zArr[7]) {
                iE += gl5.a.h(7, this.f239313m);
            }
            if (zArr[8]) {
                iE += gl5.a.h(8, this.f239314n);
            }
            if (zArr[9]) {
                iE += gl5.a.h(9, this.f239315o);
            }
            if (zArr[10]) {
                iE += gl5.a.h(10, this.f239316p);
            }
            return zArr[11] ? iE + gl5.a.e(11, this.f239317q) : iE;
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
                this.f239307d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239308e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239309f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239310g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239311h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239312i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239313m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239314n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239315o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239316p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239317q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
