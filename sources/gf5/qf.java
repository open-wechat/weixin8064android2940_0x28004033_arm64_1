package gf5;

/* loaded from: classes2.dex */
public class qf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243687d;

    /* renamed from: e, reason: collision with root package name */
    public int f243688e;

    /* renamed from: f, reason: collision with root package name */
    public int f243689f;

    /* renamed from: g, reason: collision with root package name */
    public int f243690g;

    /* renamed from: h, reason: collision with root package name */
    public int f243691h;

    /* renamed from: i, reason: collision with root package name */
    public int f243692i;

    /* renamed from: m, reason: collision with root package name */
    public int f243693m;

    /* renamed from: n, reason: collision with root package name */
    public int f243694n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f243695o = new boolean[9];

    static {
        new qf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qf parseFrom(byte[] bArr) {
        return (qf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qf)) {
            return false;
        }
        qf qfVar = (qf) fVar;
        return oy0.f.a(this.f243687d, qfVar.f243687d) && oy0.f.a(Integer.valueOf(this.f243688e), Integer.valueOf(qfVar.f243688e)) && oy0.f.a(Integer.valueOf(this.f243689f), Integer.valueOf(qfVar.f243689f)) && oy0.f.a(Integer.valueOf(this.f243690g), Integer.valueOf(qfVar.f243690g)) && oy0.f.a(Integer.valueOf(this.f243691h), Integer.valueOf(qfVar.f243691h)) && oy0.f.a(Integer.valueOf(this.f243692i), Integer.valueOf(qfVar.f243692i)) && oy0.f.a(Integer.valueOf(this.f243693m), Integer.valueOf(qfVar.f243693m)) && oy0.f.a(Integer.valueOf(this.f243694n), Integer.valueOf(qfVar.f243694n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f243695o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f243687d;
            if (gVar != null && zArr[1]) {
                aVar.b(1, gVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243688e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243689f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243690g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243691h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243692i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f243693m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f243694n);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f243687d;
            if (gVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.b(1, gVar2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243688e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f243689f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f243690g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f243691h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f243692i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f243693m);
            }
            return zArr[8] ? iE + gl5.a.e(8, this.f243694n) : iE;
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
                this.f243687d = aVar3.d(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243688e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243689f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243690g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243691h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243692i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243693m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243694n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
