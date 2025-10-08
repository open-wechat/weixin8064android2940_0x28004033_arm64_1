package uq4;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375143d;

    /* renamed from: e, reason: collision with root package name */
    public int f375144e;

    /* renamed from: f, reason: collision with root package name */
    public int f375145f;

    /* renamed from: g, reason: collision with root package name */
    public int f375146g;

    /* renamed from: h, reason: collision with root package name */
    public int f375147h;

    /* renamed from: i, reason: collision with root package name */
    public int f375148i;

    /* renamed from: m, reason: collision with root package name */
    public int f375149m;

    /* renamed from: n, reason: collision with root package name */
    public int f375150n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(Integer.valueOf(this.f375143d), Integer.valueOf(lVar.f375143d)) && oy0.f.a(Integer.valueOf(this.f375144e), Integer.valueOf(lVar.f375144e)) && oy0.f.a(Integer.valueOf(this.f375145f), Integer.valueOf(lVar.f375145f)) && oy0.f.a(Integer.valueOf(this.f375146g), Integer.valueOf(lVar.f375146g)) && oy0.f.a(Integer.valueOf(this.f375147h), Integer.valueOf(lVar.f375147h)) && oy0.f.a(Integer.valueOf(this.f375148i), Integer.valueOf(lVar.f375148i)) && oy0.f.a(Integer.valueOf(this.f375149m), Integer.valueOf(lVar.f375149m)) && oy0.f.a(Integer.valueOf(this.f375150n), Integer.valueOf(lVar.f375150n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375143d);
            aVar.e(2, this.f375144e);
            aVar.e(3, this.f375145f);
            aVar.e(4, this.f375146g);
            aVar.e(5, this.f375147h);
            aVar.e(6, this.f375148i);
            aVar.e(7, this.f375149m);
            aVar.e(8, this.f375150n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f375143d) + 0 + gl5.a.e(2, this.f375144e) + gl5.a.e(3, this.f375145f) + gl5.a.e(4, this.f375146g) + gl5.a.e(5, this.f375147h) + gl5.a.e(6, this.f375148i) + gl5.a.e(7, this.f375149m) + gl5.a.e(8, this.f375150n);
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
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lVar.f375143d = aVar3.g(iIntValue);
                return 0;
            case 2:
                lVar.f375144e = aVar3.g(iIntValue);
                return 0;
            case 3:
                lVar.f375145f = aVar3.g(iIntValue);
                return 0;
            case 4:
                lVar.f375146g = aVar3.g(iIntValue);
                return 0;
            case 5:
                lVar.f375147h = aVar3.g(iIntValue);
                return 0;
            case 6:
                lVar.f375148i = aVar3.g(iIntValue);
                return 0;
            case 7:
                lVar.f375149m = aVar3.g(iIntValue);
                return 0;
            case 8:
                lVar.f375150n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
