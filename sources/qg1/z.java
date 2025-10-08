package qg1;

/* loaded from: classes14.dex */
public class z extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f336882d;

    /* renamed from: e, reason: collision with root package name */
    public int f336883e;

    /* renamed from: f, reason: collision with root package name */
    public String f336884f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f336885g;

    /* renamed from: h, reason: collision with root package name */
    public int f336886h;

    /* renamed from: i, reason: collision with root package name */
    public int f336887i;

    /* renamed from: m, reason: collision with root package name */
    public int f336888m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f336889n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z)) {
            return false;
        }
        z zVar = (z) fVar;
        return oy0.f.a(Integer.valueOf(this.f336882d), Integer.valueOf(zVar.f336882d)) && oy0.f.a(Integer.valueOf(this.f336883e), Integer.valueOf(zVar.f336883e)) && oy0.f.a(this.f336884f, zVar.f336884f) && oy0.f.a(this.f336885g, zVar.f336885g) && oy0.f.a(Integer.valueOf(this.f336886h), Integer.valueOf(zVar.f336886h)) && oy0.f.a(Integer.valueOf(this.f336887i), Integer.valueOf(zVar.f336887i)) && oy0.f.a(Integer.valueOf(this.f336888m), Integer.valueOf(zVar.f336888m)) && oy0.f.a(this.f336889n, zVar.f336889n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f336882d);
            aVar.e(2, this.f336883e);
            String str = this.f336884f;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f336885g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f336886h);
            aVar.e(6, this.f336887i);
            aVar.e(7, this.f336888m);
            com.tencent.mm.protobuf.g gVar2 = this.f336889n;
            if (gVar2 != null) {
                aVar.b(8, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f336882d) + 0 + gl5.a.e(2, this.f336883e);
            String str2 = this.f336884f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f336885g;
            if (gVar3 != null) {
                iE += gl5.a.b(4, gVar3);
            }
            int iE2 = iE + gl5.a.e(5, this.f336886h) + gl5.a.e(6, this.f336887i) + gl5.a.e(7, this.f336888m);
            com.tencent.mm.protobuf.g gVar4 = this.f336889n;
            return gVar4 != null ? iE2 + gl5.a.b(8, gVar4) : iE2;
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
        z zVar = (z) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zVar.f336882d = aVar3.g(iIntValue);
                return 0;
            case 2:
                zVar.f336883e = aVar3.g(iIntValue);
                return 0;
            case 3:
                zVar.f336884f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zVar.f336885g = aVar3.d(iIntValue);
                return 0;
            case 5:
                zVar.f336886h = aVar3.g(iIntValue);
                return 0;
            case 6:
                zVar.f336887i = aVar3.g(iIntValue);
                return 0;
            case 7:
                zVar.f336888m = aVar3.g(iIntValue);
                return 0;
            case 8:
                zVar.f336889n = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
