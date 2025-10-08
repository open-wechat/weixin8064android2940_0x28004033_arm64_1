package uq4;

/* loaded from: classes9.dex */
public class n extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375154d;

    /* renamed from: e, reason: collision with root package name */
    public int f375155e;

    /* renamed from: f, reason: collision with root package name */
    public int f375156f;

    /* renamed from: g, reason: collision with root package name */
    public int f375157g;

    /* renamed from: h, reason: collision with root package name */
    public int f375158h;

    /* renamed from: i, reason: collision with root package name */
    public int f375159i;

    /* renamed from: m, reason: collision with root package name */
    public int f375160m;

    /* renamed from: n, reason: collision with root package name */
    public int f375161n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(Integer.valueOf(this.f375154d), Integer.valueOf(nVar.f375154d)) && oy0.f.a(Integer.valueOf(this.f375155e), Integer.valueOf(nVar.f375155e)) && oy0.f.a(Integer.valueOf(this.f375156f), Integer.valueOf(nVar.f375156f)) && oy0.f.a(Integer.valueOf(this.f375157g), Integer.valueOf(nVar.f375157g)) && oy0.f.a(Integer.valueOf(this.f375158h), Integer.valueOf(nVar.f375158h)) && oy0.f.a(Integer.valueOf(this.f375159i), Integer.valueOf(nVar.f375159i)) && oy0.f.a(Integer.valueOf(this.f375160m), Integer.valueOf(nVar.f375160m)) && oy0.f.a(Integer.valueOf(this.f375161n), Integer.valueOf(nVar.f375161n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375154d);
            aVar.e(2, this.f375155e);
            aVar.e(3, this.f375156f);
            aVar.e(4, this.f375157g);
            aVar.e(5, this.f375158h);
            aVar.e(6, this.f375159i);
            aVar.e(7, this.f375160m);
            aVar.e(8, this.f375161n);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f375154d) + 0 + gl5.a.e(2, this.f375155e) + gl5.a.e(3, this.f375156f) + gl5.a.e(4, this.f375157g) + gl5.a.e(5, this.f375158h) + gl5.a.e(6, this.f375159i) + gl5.a.e(7, this.f375160m) + gl5.a.e(8, this.f375161n);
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
        n nVar = (n) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nVar.f375154d = aVar3.g(iIntValue);
                return 0;
            case 2:
                nVar.f375155e = aVar3.g(iIntValue);
                return 0;
            case 3:
                nVar.f375156f = aVar3.g(iIntValue);
                return 0;
            case 4:
                nVar.f375157g = aVar3.g(iIntValue);
                return 0;
            case 5:
                nVar.f375158h = aVar3.g(iIntValue);
                return 0;
            case 6:
                nVar.f375159i = aVar3.g(iIntValue);
                return 0;
            case 7:
                nVar.f375160m = aVar3.g(iIntValue);
                return 0;
            case 8:
                nVar.f375161n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
