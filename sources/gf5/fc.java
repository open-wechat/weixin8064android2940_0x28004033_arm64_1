package gf5;

/* loaded from: classes2.dex */
public class fc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239933d;

    /* renamed from: e, reason: collision with root package name */
    public String f239934e;

    /* renamed from: f, reason: collision with root package name */
    public String f239935f;

    /* renamed from: g, reason: collision with root package name */
    public String f239936g;

    /* renamed from: h, reason: collision with root package name */
    public String f239937h;

    /* renamed from: i, reason: collision with root package name */
    public int f239938i;

    /* renamed from: m, reason: collision with root package name */
    public int f239939m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f239940n = new boolean[8];

    static {
        new fc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fc parseFrom(byte[] bArr) {
        return (fc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fc)) {
            return false;
        }
        fc fcVar = (fc) fVar;
        return oy0.f.a(this.f239933d, fcVar.f239933d) && oy0.f.a(this.f239934e, fcVar.f239934e) && oy0.f.a(this.f239935f, fcVar.f239935f) && oy0.f.a(this.f239936g, fcVar.f239936g) && oy0.f.a(this.f239937h, fcVar.f239937h) && oy0.f.a(Integer.valueOf(this.f239938i), Integer.valueOf(fcVar.f239938i)) && oy0.f.a(Integer.valueOf(this.f239939m), Integer.valueOf(fcVar.f239939m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239940n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239933d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239934e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239935f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239936g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f239937h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239938i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239939m);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f239933d;
            if (str6 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f239934e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f239935f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f239936g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f239937h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239938i);
            }
            return zArr[7] ? iE + gl5.a.e(7, this.f239939m) : iE;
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
                this.f239933d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239934e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239935f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239936g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239937h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239938i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239939m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
