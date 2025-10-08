package de4;

/* loaded from: classes13.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: y */
    public static final a f210594y = new a();

    /* renamed from: d */
    public int f210595d;

    /* renamed from: e */
    public int f210596e;

    /* renamed from: f */
    public int f210597f;

    /* renamed from: g */
    public int f210598g;

    /* renamed from: h */
    public int f210599h;

    /* renamed from: i */
    public int f210600i;

    /* renamed from: m */
    public int f210601m;

    /* renamed from: n */
    public int f210602n;

    /* renamed from: o */
    public int f210603o;

    /* renamed from: p */
    public int f210604p;

    /* renamed from: q */
    public int f210605q;

    /* renamed from: r */
    public int f210606r;

    /* renamed from: s */
    public int f210607s;

    /* renamed from: t */
    public long f210608t;

    /* renamed from: u */
    public long f210609u;

    /* renamed from: v */
    public int f210610v;

    /* renamed from: w */
    public int f210611w;

    /* renamed from: x */
    public final boolean[] f210612x = new boolean[18];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(Integer.valueOf(this.f210595d), Integer.valueOf(aVar.f210595d)) && oy0.f.a(Integer.valueOf(this.f210596e), Integer.valueOf(aVar.f210596e)) && oy0.f.a(Integer.valueOf(this.f210597f), Integer.valueOf(aVar.f210597f)) && oy0.f.a(Integer.valueOf(this.f210598g), Integer.valueOf(aVar.f210598g)) && oy0.f.a(Integer.valueOf(this.f210599h), Integer.valueOf(aVar.f210599h)) && oy0.f.a(Integer.valueOf(this.f210600i), Integer.valueOf(aVar.f210600i)) && oy0.f.a(Integer.valueOf(this.f210601m), Integer.valueOf(aVar.f210601m)) && oy0.f.a(Integer.valueOf(this.f210602n), Integer.valueOf(aVar.f210602n)) && oy0.f.a(Integer.valueOf(this.f210603o), Integer.valueOf(aVar.f210603o)) && oy0.f.a(Integer.valueOf(this.f210604p), Integer.valueOf(aVar.f210604p)) && oy0.f.a(Integer.valueOf(this.f210605q), Integer.valueOf(aVar.f210605q)) && oy0.f.a(Integer.valueOf(this.f210606r), Integer.valueOf(aVar.f210606r)) && oy0.f.a(Integer.valueOf(this.f210607s), Integer.valueOf(aVar.f210607s)) && oy0.f.a(Long.valueOf(this.f210608t), Long.valueOf(aVar.f210608t)) && oy0.f.a(Long.valueOf(this.f210609u), Long.valueOf(aVar.f210609u)) && oy0.f.a(Integer.valueOf(this.f210610v), Integer.valueOf(aVar.f210610v)) && oy0.f.a(Integer.valueOf(this.f210611w), Integer.valueOf(aVar.f210611w));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f210612x;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f210595d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f210596e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f210597f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f210598g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f210599h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f210600i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f210601m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f210602n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f210603o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f210604p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f210605q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f210606r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f210607s);
            }
            if (zArr[14]) {
                aVar.h(14, this.f210608t);
            }
            if (zArr[15]) {
                aVar.h(15, this.f210609u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f210610v);
            }
            if (zArr[17]) {
                aVar.e(17, this.f210611w);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f210595d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f210596e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f210597f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f210598g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f210599h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f210600i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f210601m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f210602n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f210603o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f210604p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f210605q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f210606r);
            }
            if (zArr[13]) {
                iE += gl5.a.e(13, this.f210607s);
            }
            if (zArr[14]) {
                iE += gl5.a.h(14, this.f210608t);
            }
            if (zArr[15]) {
                iE += gl5.a.h(15, this.f210609u);
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f210610v);
            }
            return zArr[17] ? iE + gl5.a.e(17, this.f210611w) : iE;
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
                this.f210595d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f210596e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f210597f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f210598g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f210599h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f210600i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f210601m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f210602n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f210603o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f210604p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f210605q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f210606r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f210607s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f210608t = aVar3.i(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f210609u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f210610v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f210611w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a) super.parseFrom(bArr);
    }
}
