package gf5;

/* loaded from: classes2.dex */
public class cs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f239048d;

    /* renamed from: e, reason: collision with root package name */
    public float f239049e;

    /* renamed from: f, reason: collision with root package name */
    public float f239050f;

    /* renamed from: g, reason: collision with root package name */
    public float f239051g;

    /* renamed from: h, reason: collision with root package name */
    public float f239052h;

    /* renamed from: i, reason: collision with root package name */
    public float f239053i;

    /* renamed from: m, reason: collision with root package name */
    public float f239054m;

    /* renamed from: n, reason: collision with root package name */
    public float f239055n;

    /* renamed from: o, reason: collision with root package name */
    public float f239056o;

    /* renamed from: p, reason: collision with root package name */
    public float f239057p;

    /* renamed from: q, reason: collision with root package name */
    public float f239058q;

    /* renamed from: r, reason: collision with root package name */
    public float f239059r;

    /* renamed from: s, reason: collision with root package name */
    public float f239060s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f239061t = new boolean[14];

    static {
        new cs();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cs parseFrom(byte[] bArr) {
        return (cs) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cs)) {
            return false;
        }
        cs csVar = (cs) fVar;
        return oy0.f.a(Float.valueOf(this.f239048d), Float.valueOf(csVar.f239048d)) && oy0.f.a(Float.valueOf(this.f239049e), Float.valueOf(csVar.f239049e)) && oy0.f.a(Float.valueOf(this.f239050f), Float.valueOf(csVar.f239050f)) && oy0.f.a(Float.valueOf(this.f239051g), Float.valueOf(csVar.f239051g)) && oy0.f.a(Float.valueOf(this.f239052h), Float.valueOf(csVar.f239052h)) && oy0.f.a(Float.valueOf(this.f239053i), Float.valueOf(csVar.f239053i)) && oy0.f.a(Float.valueOf(this.f239054m), Float.valueOf(csVar.f239054m)) && oy0.f.a(Float.valueOf(this.f239055n), Float.valueOf(csVar.f239055n)) && oy0.f.a(Float.valueOf(this.f239056o), Float.valueOf(csVar.f239056o)) && oy0.f.a(Float.valueOf(this.f239057p), Float.valueOf(csVar.f239057p)) && oy0.f.a(Float.valueOf(this.f239058q), Float.valueOf(csVar.f239058q)) && oy0.f.a(Float.valueOf(this.f239059r), Float.valueOf(csVar.f239059r)) && oy0.f.a(Float.valueOf(this.f239060s), Float.valueOf(csVar.f239060s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cs();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239061t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f239048d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f239049e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f239050f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f239051g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f239052h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f239053i);
            }
            if (zArr[7]) {
                aVar.d(7, this.f239054m);
            }
            if (zArr[8]) {
                aVar.d(8, this.f239055n);
            }
            if (zArr[9]) {
                aVar.d(9, this.f239056o);
            }
            if (zArr[10]) {
                aVar.d(10, this.f239057p);
            }
            if (zArr[11]) {
                aVar.d(11, this.f239058q);
            }
            if (zArr[12]) {
                aVar.d(12, this.f239059r);
            }
            if (!zArr[13]) {
                return 0;
            }
            aVar.d(13, this.f239060s);
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f239048d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f239049e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f239050f);
            }
            if (zArr[4]) {
                iD += gl5.a.d(4, this.f239051g);
            }
            if (zArr[5]) {
                iD += gl5.a.d(5, this.f239052h);
            }
            if (zArr[6]) {
                iD += gl5.a.d(6, this.f239053i);
            }
            if (zArr[7]) {
                iD += gl5.a.d(7, this.f239054m);
            }
            if (zArr[8]) {
                iD += gl5.a.d(8, this.f239055n);
            }
            if (zArr[9]) {
                iD += gl5.a.d(9, this.f239056o);
            }
            if (zArr[10]) {
                iD += gl5.a.d(10, this.f239057p);
            }
            if (zArr[11]) {
                iD += gl5.a.d(11, this.f239058q);
            }
            if (zArr[12]) {
                iD += gl5.a.d(12, this.f239059r);
            }
            return zArr[13] ? iD + gl5.a.d(13, this.f239060s) : iD;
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
                this.f239048d = aVar3.f(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239049e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239050f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239051g = aVar3.f(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239052h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239053i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239054m = aVar3.f(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239055n = aVar3.f(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239056o = aVar3.f(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239057p = aVar3.f(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239058q = aVar3.f(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239059r = aVar3.f(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239060s = aVar3.f(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
