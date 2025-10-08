package gf5;

/* loaded from: classes2.dex */
public class ci extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239001d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f239002e;

    /* renamed from: f, reason: collision with root package name */
    public int f239003f;

    /* renamed from: g, reason: collision with root package name */
    public long f239004g;

    /* renamed from: h, reason: collision with root package name */
    public int f239005h;

    /* renamed from: i, reason: collision with root package name */
    public int f239006i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239007m;

    /* renamed from: n, reason: collision with root package name */
    public String f239008n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f239009o = new boolean[9];

    static {
        new ci();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ci parseFrom(byte[] bArr) {
        return (ci) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ci)) {
            return false;
        }
        ci ciVar = (ci) fVar;
        return oy0.f.a(Integer.valueOf(this.f239001d), Integer.valueOf(ciVar.f239001d)) && oy0.f.a(Boolean.valueOf(this.f239002e), Boolean.valueOf(ciVar.f239002e)) && oy0.f.a(Integer.valueOf(this.f239003f), Integer.valueOf(ciVar.f239003f)) && oy0.f.a(Long.valueOf(this.f239004g), Long.valueOf(ciVar.f239004g)) && oy0.f.a(Integer.valueOf(this.f239005h), Integer.valueOf(ciVar.f239005h)) && oy0.f.a(Integer.valueOf(this.f239006i), Integer.valueOf(ciVar.f239006i)) && oy0.f.a(this.f239007m, ciVar.f239007m) && oy0.f.a(this.f239008n, ciVar.f239008n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ci();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239009o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239001d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f239002e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239003f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f239004g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239005h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239006i);
            }
            com.tencent.mm.protobuf.g gVar = this.f239007m;
            if (gVar != null && zArr[7]) {
                aVar.b(7, gVar);
            }
            String str = this.f239008n;
            if (str != null && zArr[8]) {
                aVar.j(8, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239001d) : 0;
            if (zArr[2]) {
                iE += gl5.a.a(2, this.f239002e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239003f);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f239004g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f239005h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239006i);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239007m;
            if (gVar2 != null && zArr[7]) {
                iE += gl5.a.b(7, gVar2);
            }
            String str2 = this.f239008n;
            return (str2 == null || !zArr[8]) ? iE : iE + gl5.a.j(8, str2);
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
                this.f239001d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239002e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239003f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239004g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239005h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239006i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239007m = aVar3.d(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239008n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
