package com.tencent.mm.plugin.vqm;

/* loaded from: classes2.dex */
public class z extends com.tencent.mm.protobuf.f {

    /* renamed from: v, reason: collision with root package name */
    public static final z f167512v = new z();

    /* renamed from: d, reason: collision with root package name */
    public long f167513d;

    /* renamed from: e, reason: collision with root package name */
    public long f167514e;

    /* renamed from: f, reason: collision with root package name */
    public long f167515f;

    /* renamed from: g, reason: collision with root package name */
    public long f167516g;

    /* renamed from: h, reason: collision with root package name */
    public int f167517h;

    /* renamed from: i, reason: collision with root package name */
    public long f167518i;

    /* renamed from: m, reason: collision with root package name */
    public long f167519m;

    /* renamed from: n, reason: collision with root package name */
    public int f167520n;

    /* renamed from: o, reason: collision with root package name */
    public int f167521o;

    /* renamed from: p, reason: collision with root package name */
    public int f167522p;

    /* renamed from: q, reason: collision with root package name */
    public int f167523q;

    /* renamed from: r, reason: collision with root package name */
    public int f167524r;

    /* renamed from: s, reason: collision with root package name */
    public int f167525s;

    /* renamed from: t, reason: collision with root package name */
    public long f167526t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f167527u = new boolean[15];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z)) {
            return false;
        }
        z zVar = (z) fVar;
        return oy0.f.a(Long.valueOf(this.f167513d), Long.valueOf(zVar.f167513d)) && oy0.f.a(Long.valueOf(this.f167514e), Long.valueOf(zVar.f167514e)) && oy0.f.a(Long.valueOf(this.f167515f), Long.valueOf(zVar.f167515f)) && oy0.f.a(Long.valueOf(this.f167516g), Long.valueOf(zVar.f167516g)) && oy0.f.a(Integer.valueOf(this.f167517h), Integer.valueOf(zVar.f167517h)) && oy0.f.a(Long.valueOf(this.f167518i), Long.valueOf(zVar.f167518i)) && oy0.f.a(Long.valueOf(this.f167519m), Long.valueOf(zVar.f167519m)) && oy0.f.a(Integer.valueOf(this.f167520n), Integer.valueOf(zVar.f167520n)) && oy0.f.a(Integer.valueOf(this.f167521o), Integer.valueOf(zVar.f167521o)) && oy0.f.a(Integer.valueOf(this.f167522p), Integer.valueOf(zVar.f167522p)) && oy0.f.a(Integer.valueOf(this.f167523q), Integer.valueOf(zVar.f167523q)) && oy0.f.a(Integer.valueOf(this.f167524r), Integer.valueOf(zVar.f167524r)) && oy0.f.a(Integer.valueOf(this.f167525s), Integer.valueOf(zVar.f167525s)) && oy0.f.a(Long.valueOf(this.f167526t), Long.valueOf(zVar.f167526t));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f167527u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f167513d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f167514e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f167515f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f167516g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f167517h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f167518i);
            }
            if (zArr[7]) {
                aVar.h(7, this.f167519m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f167520n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f167521o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f167522p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f167523q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f167524r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f167525s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f167526t);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f167513d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f167514e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f167515f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f167516g);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f167517h);
            }
            if (zArr[6]) {
                iH += gl5.a.h(6, this.f167518i);
            }
            if (zArr[7]) {
                iH += gl5.a.h(7, this.f167519m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f167520n);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f167521o);
            }
            if (zArr[10]) {
                iH += gl5.a.e(10, this.f167522p);
            }
            if (zArr[11]) {
                iH += gl5.a.e(11, this.f167523q);
            }
            if (zArr[12]) {
                iH += gl5.a.e(12, this.f167524r);
            }
            if (zArr[13]) {
                iH += gl5.a.e(13, this.f167525s);
            }
            return zArr[14] ? iH + gl5.a.h(14, this.f167526t) : iH;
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
                this.f167513d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f167514e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f167515f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f167516g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f167517h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f167518i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f167519m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f167520n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f167521o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f167522p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f167523q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f167524r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f167525s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f167526t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (z) super.parseFrom(bArr);
    }
}
