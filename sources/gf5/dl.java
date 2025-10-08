package gf5;

/* loaded from: classes2.dex */
public class dl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239347d;

    /* renamed from: e, reason: collision with root package name */
    public int f239348e;

    /* renamed from: f, reason: collision with root package name */
    public int f239349f;

    /* renamed from: g, reason: collision with root package name */
    public int f239350g;

    /* renamed from: h, reason: collision with root package name */
    public int f239351h;

    /* renamed from: i, reason: collision with root package name */
    public int f239352i;

    /* renamed from: m, reason: collision with root package name */
    public int f239353m;

    /* renamed from: n, reason: collision with root package name */
    public int f239354n;

    /* renamed from: o, reason: collision with root package name */
    public int f239355o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f239356p = new boolean[10];

    static {
        new dl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dl parseFrom(byte[] bArr) {
        return (dl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dl)) {
            return false;
        }
        dl dlVar = (dl) fVar;
        return oy0.f.a(this.f239347d, dlVar.f239347d) && oy0.f.a(Integer.valueOf(this.f239348e), Integer.valueOf(dlVar.f239348e)) && oy0.f.a(Integer.valueOf(this.f239349f), Integer.valueOf(dlVar.f239349f)) && oy0.f.a(Integer.valueOf(this.f239350g), Integer.valueOf(dlVar.f239350g)) && oy0.f.a(Integer.valueOf(this.f239351h), Integer.valueOf(dlVar.f239351h)) && oy0.f.a(Integer.valueOf(this.f239352i), Integer.valueOf(dlVar.f239352i)) && oy0.f.a(Integer.valueOf(this.f239353m), Integer.valueOf(dlVar.f239353m)) && oy0.f.a(Integer.valueOf(this.f239354n), Integer.valueOf(dlVar.f239354n)) && oy0.f.a(Integer.valueOf(this.f239355o), Integer.valueOf(dlVar.f239355o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239356p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239347d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239348e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239349f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239350g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239351h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239352i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239353m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f239354n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f239355o);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f239347d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239348e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239349f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239350g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f239351h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239352i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f239353m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f239354n);
            }
            return zArr[9] ? iE + gl5.a.e(9, this.f239355o) : iE;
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
                this.f239347d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239348e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239349f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239350g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239351h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239352i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239353m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239354n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239355o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
